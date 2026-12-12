# Recomendaciones — Contrato de evento

Consume mensajes JSON publicados por `ms-reproduccion` en RabbitMQ, routing key `reproduccion.progreso`.

```json
{
  "usuarioId": 1,
  "contenidoId": 10,
  "genero": "Ciencia ficción",
  "progresoSegundos": 120,
  "estado": "en_progreso"
}
```

`usuarioId` es obligatorio; un género vacío no añade afinidad. Los errores se reintentan y, tras tres intentos, el mensaje se conserva en `streamverse.recomendaciones.reproduccion.dlq`.
