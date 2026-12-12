# Recomendaciones (`recomendaciones`) — Railway

Worker Spring Boot que consume eventos de progreso desde RabbitMQ y actualiza las afinidades por género en PostgreSQL.

- Root directory Railway: `ms/recomendaciones`
- Cola: `streamverse.recomendaciones.reproduccion`
- Routing key: `reproduccion.progreso`
- Health check: `/health`
- Compilar y probar: `mvn clean verify`

Consulta [`docs/`](docs/00_Resumen.md) y la guía de Railway en `infra/README.md`.
