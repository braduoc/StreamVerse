# Notificaciones — Contrato de evento

Consume mensajes JSON publicados por `ms-suscripciones` en RabbitMQ, routing key `suscripciones.activada`.

```json
{
  "tipo": "SUSCRIPCION_ACTIVADA",
  "usuarioId": 1,
  "canal": "EMAIL",
  "asunto": "Tu suscripción está activa",
  "mensaje": "Ya puedes disfrutar todo el catálogo."
}
```

`usuarioId` es obligatorio. `tipo` admite `ESTRENO`, `SUSCRIPCION_ACTIVADA` y `SUSCRIPCION_CANCELADA`. Los eventos fallidos tras tres intentos se conservan en `streamverse.notificaciones.suscripciones.dlq`.
