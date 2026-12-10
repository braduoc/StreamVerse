# Secrets necesarios para el pipeline CI/CD

El workflow `.github/workflows/ci-cd.yml` necesita que configures estos
secrets en GitHub: **Settings → Secrets and variables → Actions → New
repository secret**. Ninguno se escribe en el código ni en este repo.

| Secret | Para qué se usa | Cómo se obtiene |
|---|---|---|
| `AWS_ACCESS_KEY_ID` | Autenticación AWS (push a ECR, SAM deploy, provisionar) | IAM → Users → Security credentials |
| `AWS_SECRET_ACCESS_KEY` | Idem | Se genera junto al access key (solo se ve una vez) |
| `AWS_REGION` | Región donde está todo (ej: `us-east-1`) | La que usaste en `infra/provision-cloud.sh` |
| `ECR_REGISTRY` | Host del registro ECR (ej: `123456789012.dkr.ecr.us-east-1.amazonaws.com`) | `aws ecr describe-repositories` o la consola de ECR |
| `DB_PASSWORD` | Password de la base de datos RDS que crea `provision-cloud.sh` | La defines tú, usa una segura |
| `SWARM_MANAGER_HOST` | IP pública del nodo manager de Docker Swarm | La IP de la instancia donde corriste `swarm-init-manager.sh` |
| `SWARM_SSH_USER` | Usuario SSH del nodo manager (ej: `ubuntu`, `ec2-user`) | Depende de la AMI usada |
| `SWARM_SSH_PRIVATE_KEY` | Llave privada SSH (contenido completo del `.pem`) | La llave que usas para entrar por SSH al manager |

## Permisos IAM mínimos recomendados

El usuario/rol de `AWS_ACCESS_KEY_ID` necesita poder:
- `ecr:GetAuthorizationToken`, `ecr:BatchCheckLayerAvailability`, `ecr:PutImage`, `ecr:InitiateLayerUpload`, `ecr:UploadLayerPart`, `ecr:CompleteLayerUpload`
- `rds:*`, `sqs:*`, `s3:*` (para `provision-cloud.sh`)
- `lambda:*`, `cloudformation:*`, `iam:PassRole` (para `sam deploy`)
- `sts:GetCallerIdentity`

Para el video (IE13/IE14): basta con mostrar esta tabla y explicar brevemente
qué hace cada secreto — no necesitas mostrar los valores reales en pantalla.
