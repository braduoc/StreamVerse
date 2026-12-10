# Recomendaciones — Contrato del evento

## Evento de entrada (desde EventBridge)

```json
{
  "detail-type": "ProgresoReproduccion",
  "source": "streamverse.reproduccion",
  "detail": {
    "usuarioId": 1,
    "contenidoId": 10,
    "genero": "Ciencia ficción",
    "progresoSegundos": 120,
    "estado": "en_progreso"
  }
}
```

## Resultado de la invocación (uso interno / pruebas)

```json
{
  "status": "ok",
  "usuarioId": 1,
  "recomendaciones": ["Ciencia ficción", "Drama", "Documental"]
}
```

## Notas

- En producción, EventBridge invoca la función de forma **asíncrona**; el valor de retorno no es consumido por nadie, pero se mantiene para poder probar la función de forma aislada (unit test / invocación manual con `sam local invoke`).
- Los errores deben lanzar una excepción para que EventBridge/Lambda apliquen la política de reintentos configurada (no se deben "tragar" errores silenciosamente).
