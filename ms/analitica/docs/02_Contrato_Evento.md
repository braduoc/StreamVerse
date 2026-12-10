# Analitica — Contrato del evento

## Evento de entrada (desde EventBridge)

```json
{
  "detail-type": "ProgresoReproduccion",
  "source": "streamverse.reproduccion",
  "detail": {
    "usuarioId": 1,
    "contenidoId": 10,
    "genero": "Drama",
    "estado": "en_progreso",
    "progresoSegundos": 30
  }
}
```

## Resultado de la invocación (uso interno / pruebas)

```json
{
  "status": "ok",
  "contenidoId": 10,
  "totalEventosContenido": 1
}
```

## Notas

- En producción, EventBridge invoca la función de forma **asíncrona**; el valor de retorno no es consumido por nadie, pero se mantiene para poder probar la función de forma aislada (unit test / invocación manual con `sam local invoke`).
- Los errores deben lanzar una excepción para que EventBridge/Lambda apliquen la política de reintentos configurada (no se deben "tragar" errores silenciosamente).
