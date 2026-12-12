# Analitica (`analitica`) — Railway

Worker Spring Boot que consume eventos de progreso de reproducción desde RabbitMQ y persiste métricas en PostgreSQL.

- Root directory Railway: `ms/analitica`
- Cola: `streamverse.analitica.reproduccion`
- Routing key: `reproduccion.progreso`
- Health check: `/health`
- Compilar y probar: `mvn clean verify`

Consulta [`docs/`](docs/00_Resumen.md) y la guía de Railway en `infra/README.md`.
