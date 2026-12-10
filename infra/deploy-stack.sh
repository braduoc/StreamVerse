#!/usr/bin/env bash
# Despliega (o actualiza) el stack de StreamVerse en el clúster Swarm.
# Ejecutar en el nodo MANAGER, desde la raíz del repo.
#
# Uso:
#   REGISTRY=123456789.dkr.ecr.us-east-1.amazonaws.com/streamverse \
#   TAG=latest \
#   ./infra/deploy-stack.sh

set -euo pipefail

STACK_NAME="${STACK_NAME:-streamverse}"

echo "Desplegando stack '${STACK_NAME}' con imágenes de REGISTRY=${REGISTRY:-streamverse} TAG=${TAG:-latest}"
docker stack deploy -c docker-compose.yml "${STACK_NAME}"

echo ""
echo "Servicios del stack:"
docker stack services "${STACK_NAME}"

echo ""
echo "Para ver en qué nodo quedó cada réplica:"
echo "  docker service ps ${STACK_NAME}_reproduccion"
