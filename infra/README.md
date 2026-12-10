# Infraestructura — clúster Docker Swarm y provisión cloud

## Qué hay en esta carpeta

| Script | Para qué |
|---|---|
| `swarm-init-manager.sh` | Convierte un nodo en el **manager** del clúster Swarm |
| `swarm-join-worker.sh` | Une un nodo como **worker** al clúster |
| `deploy-stack.sh` | Despliega/actualiza `docker-compose.yml` como stack en Swarm |
| `provision-cloud.sh` | Crea en AWS: la base de datos (RDS), la cola (SQS+DLQ), el bucket (S3) y los repositorios de imágenes (ECR) |
| `teardown-cloud.sh` | Borra esos recursos cuando ya grabaron el video (**para no seguir pagando**) |

## 1. Armar el clúster (2 nodos mínimo)

Necesitan **al menos 2 máquinas** con Docker instalado (dos instancias EC2 pequeñas sirven; también puede ser su notebook + una EC2, o dos EC2). No vale usar un solo nodo y llamarlo "clúster" — el docente pide ver réplicas repartidas en más de un nodo.

**En el nodo que será manager:**
```bash
./infra/swarm-init-manager.sh
```
Esto imprime un comando `docker swarm join --token ...` — cópienlo completo.

**En el nodo que será worker**, peguen ese comando (o usen el script):
```bash
./infra/swarm-join-worker.sh <TOKEN> <IP_DEL_MANAGER>:2377
```

**Verificar desde el manager:**
```bash
docker node ls
```
Deben ver 2 filas: una `Leader` (manager) y una `Ready` (worker).

## 2. Por qué la red no fuerza el driver en cada servicio

El `docker-compose.yml` declara `streamverse-net` como `driver: overlay`. Esto **requiere que el daemon esté en modo Swarm** (paso 1 ya lo deja así). Una vez en modo Swarm, tanto `docker compose up` (para probar local, IE2) como `docker stack deploy` (para el clúster, IE3/IE7) funcionan con el mismo archivo, sin tener que mantener dos versiones del compose.

## 3. Desplegar la aplicación

Desde el **manager**, en la raíz del repo:
```bash
REGISTRY=<ECR_REGISTRY>/streamverse TAG=latest ./infra/deploy-stack.sh
```

Revisar:
```bash
docker stack services streamverse
docker service ps streamverse_reproduccion   # en qué nodo quedó cada réplica
```

## 4. Probar el escalado (IE8)

```bash
docker service scale streamverse_reproduccion=5
docker service ps streamverse_reproduccion      # ver las nuevas réplicas repartiéndose
curl http://<IP_MANAGER>:8083/api/reproducciones  # confirmar que sigue respondiendo

docker service scale streamverse_reproduccion=1   # volver a bajar
```

## 5. Provisión cloud (IE5)

```bash
export DB_PASSWORD="defina-una-clave-aqui"   # nunca la escriban en un archivo versionado
export AWS_REGION=us-east-1
./infra/provision-cloud.sh
```

Esto deja las variables generadas en `infra/.env.generated` (ese archivo **no se sube a GitHub**, está en `.gitignore`). El pipeline de CI/CD corre este mismo script automáticamente (ver `.github/workflows/ci-cd.yml`).

Al terminar de grabar el video:
```bash
./infra/teardown-cloud.sh
```

## Notas de seguridad

- Ninguna contraseña está escrita en este repositorio: `DB_PASSWORD` se pasa por variable de entorno, y en el pipeline vive como *secret* de GitHub Actions (`Settings → Secrets and variables → Actions`).
- `infra/.env.generated` está en `.gitignore`: nunca se commitea porque contiene URLs de recursos de su cuenta de AWS.
