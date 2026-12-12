# Analitica — Contrato de evento

Consume mensajes JSON publicados por `ms-reproduccion` en RabbitMQ, routing key `reproduccion.progreso`.

```json
{
  "usuarioId": 1,
  "contenidoId": 10,
  "genero": "Drama",
  "estado": "en_progreso",
  "progresoSegundos": 30,
  "timestamp": "2026-12-11T20:00:00Z"
}
```

`usuarioId` y `contenidoId` son obligatorios. `timestamp` se completa al procesar si no viene informado. Los mensajes que fallen después de tres intentos quedan en `streamverse.analitica.reproduccion.dlq`.
