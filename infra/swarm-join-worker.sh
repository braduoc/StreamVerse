#!/usr/bin/env bash
# Ejecutar en el nodo que será WORKER del clúster Swarm.
#
# Uso:
#   chmod +x swarm-join-worker.sh
#   ./swarm-join-worker.sh <JOIN_TOKEN> <MANAGER_IP>:2377
#
# <JOIN_TOKEN> y <MANAGER_IP> los imprime swarm-init-manager.sh al final.
# Ejemplo real:
#   ./swarm-join-worker.sh SWMTKN-1-xxxxx... 10.0.1.23:2377

set -euo pipefail

if [ $# -lt 2 ]; then
  echo "Uso: $0 <JOIN_TOKEN> <MANAGER_IP:PUERTO>"
  echo "El token y la IP los entrega swarm-init-manager.sh"
  exit 1
fi

TOKEN="$1"
MANAGER_ADDR="$2"

echo "Uniendo este nodo como worker a ${MANAGER_ADDR}..."
docker swarm join --token "${TOKEN}" "${MANAGER_ADDR}"

echo ""
echo "Listo. Verifica desde el MANAGER con:"
echo "  docker node ls"
