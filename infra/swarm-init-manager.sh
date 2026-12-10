#!/usr/bin/env bash
# Ejecutar en el nodo que será MANAGER del clúster Swarm.
#
# Uso:
#   chmod +x swarm-init-manager.sh
#   ./swarm-init-manager.sh
#
# Al terminar, imprime el comando exacto que hay que copiar y correr en
# cada nodo WORKER para que se una al clúster.

set -euo pipefail

# IP por la que los demás nodos van a alcanzar a este manager.
# En AWS EC2 normalmente es la IP privada (los nodos están en la misma VPC).
ADVERTISE_IP="${1:-$(hostname -I | awk '{print $1}')}"

echo "Inicializando Swarm con IP de anuncio: ${ADVERTISE_IP}"
docker swarm init --advertise-addr "${ADVERTISE_IP}"

echo ""
echo "Manager listo. Estado del clúster:"
docker node ls

echo ""
echo "Token y comando para unir un WORKER (cópialo en el otro nodo):"
docker swarm join-token worker

echo ""
echo "Red overlay de la aplicación (se crea sola al hacer 'docker stack deploy',"
echo "este paso es solo informativo):"
echo "  streamverse-net (driver overlay, attachable)"
