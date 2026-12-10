#!/usr/bin/env bash
# Provisiona los recursos cloud de StreamVerse: base de datos (RDS), cola
# (SQS + DLQ), almacenamiento (S3) y los repositorios de imágenes (ECR).
#
# Responde a IE5 de la EP3: "el pipeline incluye y documenta todas las
# etapas de creación de BD, colas y almacenamiento". Este script lo corre
# el pipeline de CI/CD (ver .github/workflows/ci-cd.yml), y también se
# puede correr a mano para probar antes de automatizarlo.
#
# Requiere: AWS CLI configurado (aws configure) con permisos para RDS,
# SQS, S3 y ECR. La contraseña de la base de datos NUNCA se escribe aquí:
# se lee de la variable de entorno DB_PASSWORD (ver infra/README.md).
#
# Uso:
#   export DB_PASSWORD="defina-una-clave-segura"
#   ./infra/provision-cloud.sh

set -euo pipefail

# ---------- Configuración ----------
AWS_REGION="${AWS_REGION:-us-east-1}"
PROJECT="streamverse"

DB_INSTANCE_ID="${PROJECT}-suscripciones-db"
DB_NAME="suscripcionesdb"
DB_USER="${DB_USER:-streamverse_admin}"
DB_INSTANCE_CLASS="${DB_INSTANCE_CLASS:-db.t4g.micro}"

QUEUE_NAME="${PROJECT}-suscripcion-activada"
DLQ_NAME="${QUEUE_NAME}-dlq"

BUCKET_NAME="${BUCKET_NAME:-${PROJECT}-datalake-$(aws sts get-caller-identity --query Account --output text)}"

ECR_REPOS=(usuarios-svc catalogo-svc reproduccion-svc suscripciones-svc)

if [ -z "${DB_PASSWORD:-}" ]; then
  echo "ERROR: define DB_PASSWORD como variable de entorno antes de correr este script."
  echo "       export DB_PASSWORD='una-clave-segura-de-al-menos-12-caracteres'"
  exit 1
fi

echo "== Región: ${AWS_REGION} | Proyecto: ${PROJECT} =="

# ---------- 1) Base de datos (RDS Postgres) ----------
# Requisito que resuelve: ms-suscripciones necesita persistencia real en la
# nube (en el esqueleto local usa H2 en memoria). Ver GUIA_PasoAPaso_StreamVerse.md.
echo ""
echo "[1/4] Base de datos: ${DB_INSTANCE_ID}"
if aws rds describe-db-instances --db-instance-identifier "${DB_INSTANCE_ID}" --region "${AWS_REGION}" >/dev/null 2>&1; then
  echo "  Ya existe, se omite la creación."
else
  aws rds create-db-instance \
    --db-instance-identifier "${DB_INSTANCE_ID}" \
    --db-name "${DB_NAME}" \
    --db-instance-class "${DB_INSTANCE_CLASS}" \
    --engine postgres \
    --engine-version 16.4 \
    --allocated-storage 20 \
    --master-username "${DB_USER}" \
    --master-user-password "${DB_PASSWORD}" \
    --backup-retention-period 1 \
    --no-multi-az \
    --publicly-accessible \
    --region "${AWS_REGION}" \
    --tags Key=proyecto,Value="${PROJECT}"
  echo "  Creando... (tarda varios minutos; el pipeline sigue sin esperarla)"
fi

# ---------- 2) Cola (SQS + Dead Letter Queue) ----------
# Requisito que resuelve: notificar al usuario cuando se activa su
# suscripción, sin que ms-suscripciones espere a ms-notificaciones (IE11).
echo ""
echo "[2/4] Cola: ${QUEUE_NAME} (+ DLQ: ${DLQ_NAME})"

DLQ_URL=$(aws sqs create-queue --queue-name "${DLQ_NAME}" --region "${AWS_REGION}" \
  --query QueueUrl --output text)
DLQ_ARN=$(aws sqs get-queue-attributes --queue-url "${DLQ_URL}" \
  --attribute-names QueueArn --region "${AWS_REGION}" --query Attributes.QueueArn --output text)

REDRIVE_POLICY=$(cat <<JSON
{"deadLetterTargetArn":"${DLQ_ARN}","maxReceiveCount":"3"}
JSON
)

QUEUE_URL=$(aws sqs create-queue --queue-name "${QUEUE_NAME}" --region "${AWS_REGION}" \
  --attributes "{\"MessageRetentionPeriod\":\"345600\",\"RedrivePolicy\":\"$(echo "${REDRIVE_POLICY}" | sed 's/"/\\"/g')\"}" \
  --query QueueUrl --output text)

echo "  Cola principal: ${QUEUE_URL}"
echo "  Retención: 4 días (345600s) | DLQ tras 3 reintentos fallidos"

# ---------- 3) Almacenamiento (S3, data lake de Recomendaciones/Analítica) ----------
echo ""
echo "[3/4] Bucket S3: ${BUCKET_NAME}"
if aws s3api head-bucket --bucket "${BUCKET_NAME}" --region "${AWS_REGION}" 2>/dev/null; then
  echo "  Ya existe, se omite la creación."
else
  if [ "${AWS_REGION}" = "us-east-1" ]; then
    aws s3api create-bucket --bucket "${BUCKET_NAME}" --region "${AWS_REGION}"
  else
    aws s3api create-bucket --bucket "${BUCKET_NAME}" --region "${AWS_REGION}" \
      --create-bucket-configuration LocationConstraint="${AWS_REGION}"
  fi
  aws s3api put-bucket-encryption --bucket "${BUCKET_NAME}" --server-side-encryption-configuration \
    '{"Rules":[{"ApplyServerSideEncryptionByDefault":{"SSEAlgorithm":"AES256"}}]}'
fi

# ---------- 4) Repositorios ECR (para las imágenes de los 4 microservicios) ----------
echo ""
echo "[4/4] Repositorios ECR"
for repo in "${ECR_REPOS[@]}"; do
  if aws ecr describe-repositories --repository-names "${PROJECT}/${repo}" --region "${AWS_REGION}" >/dev/null 2>&1; then
    echo "  ${PROJECT}/${repo}: ya existe"
  else
    aws ecr create-repository --repository-name "${PROJECT}/${repo}" --region "${AWS_REGION}" \
      --image-scanning-configuration scanOnPush=true >/dev/null
    echo "  ${PROJECT}/${repo}: creado"
  fi
done

# ---------- Resumen para .env (consumido por el pipeline y por docker-compose) ----------
ACCOUNT_ID=$(aws sts get-caller-identity --query Account --output text)
cat > infra/.env.generated <<EOF
AWS_REGION=${AWS_REGION}
SQS_QUEUE_URL=${QUEUE_URL}
SQS_DLQ_URL=${DLQ_URL}
S3_BUCKET=${BUCKET_NAME}
RDS_ENDPOINT_PENDING=consultar con: aws rds describe-db-instances --db-instance-identifier ${DB_INSTANCE_ID} --query 'DBInstances[0].Endpoint.Address' --output text
ECR_REGISTRY=${ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com
EOF

echo ""
echo "== Listo. Variables guardadas en infra/.env.generated =="
cat infra/.env.generated
