#!/usr/bin/env bash
# Elimina los recursos creados por provision-cloud.sh.
#
# IMPORTANTE: RDS sigue cobrando mientras exista, aunque esté "apagado".
# Corran este script apenas terminen de grabar el video, para no gastar
# de más en su cuenta de AWS.
#
# Uso:
#   ./infra/teardown-cloud.sh

set -euo pipefail

AWS_REGION="${AWS_REGION:-us-east-1}"
PROJECT="streamverse"
DB_INSTANCE_ID="${PROJECT}-suscripciones-db"
QUEUE_NAME="${PROJECT}-suscripcion-activada"
DLQ_NAME="${QUEUE_NAME}-dlq"

echo "Esto va a BORRAR los recursos de AWS creados para la demo. ¿Continuar? (escriba 'si')"
read -r CONFIRM
if [ "${CONFIRM}" != "si" ]; then
  echo "Cancelado."
  exit 0
fi

echo "Eliminando base de datos ${DB_INSTANCE_ID}..."
aws rds delete-db-instance \
  --db-instance-identifier "${DB_INSTANCE_ID}" \
  --skip-final-snapshot \
  --region "${AWS_REGION}" || echo "  (no existía o ya se estaba eliminando)"

echo "Eliminando colas..."
QUEUE_URL=$(aws sqs get-queue-url --queue-name "${QUEUE_NAME}" --region "${AWS_REGION}" --query QueueUrl --output text 2>/dev/null || true)
[ -n "${QUEUE_URL}" ] && aws sqs delete-queue --queue-url "${QUEUE_URL}" --region "${AWS_REGION}"
DLQ_URL=$(aws sqs get-queue-url --queue-name "${DLQ_NAME}" --region "${AWS_REGION}" --query QueueUrl --output text 2>/dev/null || true)
[ -n "${DLQ_URL}" ] && aws sqs delete-queue --queue-url "${DLQ_URL}" --region "${AWS_REGION}"

echo "NOTA: el bucket S3 y los repos ECR no se borran automáticamente"
echo "(pueden tener contenido importante). Si quieren borrarlos también:"
echo "  aws s3 rb s3://NOMBRE-DEL-BUCKET --force"
echo "  aws ecr delete-repository --repository-name streamverse/usuarios-svc --force"
echo ""
echo "No olviden también:"
echo "  - Apagar las instancias EC2 del clúster Swarm (o terminarlas)"
echo "  - Borrar el API Gateway si lo crearon solo para la demo"
echo ""
echo "Listo."
