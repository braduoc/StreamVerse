# Suscripciones — Contrato de la API REST

## Base

- **Base path**: `/api/suscripciones`
- **Formato**: JSON — **Puerto**: 8080 (configurable con `PORT`)

## Recursos

| Método | Ruta | Códigos de estado | Descripción |
|--------|------|-------------------|-------------|
| GET | `/api/suscripciones` | 200 | Lista todos los recursos |
| GET | `/api/suscripciones/{id}` | 200 / 404 | Obtiene un recurso por id |
| POST | `/api/suscripciones` | 201 / 400 | Crea un recurso |
| PUT | `/api/suscripciones/{id}` | 200 / 404 / 400 | Actualiza un recurso |
| DELETE | `/api/suscripciones/{id}` | 204 / 404 | Elimina un recurso |

## Atributos de un recurso

| Campo | Tipo | Obligatorio | Descripción |
|-------|------|-------------|-------------|
| id | Long | - | Identificador autogenerado |
| usuarioId | Long | Sí | Id del suscriptor |
| plan | String | Sí | Plan contratado (Basico/Estandar/Premium) |
| estado | String | No | Estado (activa/cancelada/vencida) |
| fechaRenovacion | String | No | Próxima fecha de renovación (ISO-8601) |

## Ejemplos con curl

```bash
curl api/suscripciones  # ejecutar junto al host, ver docs/04_Despliegue.md
curl -X POST http://localhost:8080/api/suscripciones -H "Content-Type: application/json" -d '{}'
curl http://localhost:8080/api/suscripciones
curl http://localhost:8080/api/suscripciones/1
curl -X PUT http://localhost:8080/api/suscripciones/1 -H "Content-Type: application/json" -d '{}'
curl -X DELETE http://localhost:8080/api/suscripciones/1
```
