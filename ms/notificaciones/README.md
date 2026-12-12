# Notificaciones (`notificaciones`) — Railway

Worker Spring Boot que consume eventos de suscripción desde RabbitMQ. El adaptador actual registra los envíos en el log; el envío real requiere integrar un proveedor externo de correo o push.

- Root directory Railway: `ms/notificaciones`
- Cola: `streamverse.notificaciones.suscripciones`
- Routing key: `suscripciones.#`
- Health check: `/health`
- Compilar y probar: `mvn clean verify`

Consulta [`docs/`](docs/00_Resumen.md) y la guía de Railway en `infra/README.md`.
