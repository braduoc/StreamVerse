# Notificaciones — Contrato del evento

## Evento de entrada (desde EventBridge)

```json
{
  "detail-type": "SuscripcionActivada",
  "source": "streamverse.suscripciones",
  "detail": {
    "tipo": "SUSCRIPCION_ACTIVADA",
    "usuarioId": 1,
    "canal": "EMAIL",
    "asunto": "Tu suscripción está activa",
    "mensaje": "Ya puedes disfrutar todo el catálogo."
  }
}
```

## Resultado de la invocación (uso interno / pruebas)

```json
{
  "status": "ok",
  "usuarioId": 1,
  "tipo": "SUSCRIPCION_ACTIVADA"
}
```

## Notas

- En producción, EventBridge invoca la función de forma **asíncrona**; el valor de retorno no es consumido por nadie, pero se mantiene para poder probar la función de forma aislada (unit test / invocación manual con `sam local invoke`).
- Los errores deben lanzar una excepción para que EventBridge/Lambda apliquen la política de reintentos configurada (no se deben "tragar" errores silenciosamente).
