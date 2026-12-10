# Reproduccion — Contrato de la API REST

## Base

- **Base path**: `/api/reproducciones`
- **Formato**: JSON — **Puerto**: 8080 (configurable con `PORT`)

## Recursos

| Método | Ruta | Códigos de estado | Descripción |
|--------|------|-------------------|-------------|
| GET | `/api/reproducciones` | 200 | Lista todos los recursos |
| GET | `/api/reproducciones/{id}` | 200 / 404 | Obtiene un recurso por id |
| POST | `/api/reproducciones` | 201 / 400 | Crea un recurso |
| PUT | `/api/reproducciones/{id}` | 200 / 404 / 400 | Actualiza un recurso |
| DELETE | `/api/reproducciones/{id}` | 204 / 404 | Elimina un recurso |

## Atributos de un recurso

| Campo | Tipo | Obligatorio | Descripción |
|-------|------|-------------|-------------|
| id | Long | - | Identificador autogenerado |
| usuarioId | Long | Sí | Id del suscriptor que reproduce |
| contenidoId | Long | Sí | Id del contenido reproducido |
| progresoSegundos | Integer | No | Progreso guardado en segundos ('continue watching') |
| estado | String | No | Estado (en_progreso/completado) |

## Ejemplos con curl

```bash
curl api/reproducciones  # ejecutar junto al host, ver docs/04_Despliegue.md
curl -X POST http://localhost:8080/api/reproducciones -H "Content-Type: application/json" -d '{}'
curl http://localhost:8080/api/reproducciones
curl http://localhost:8080/api/reproducciones/1
curl -X PUT http://localhost:8080/api/reproducciones/1 -H "Content-Type: application/json" -d '{}'
curl -X DELETE http://localhost:8080/api/reproducciones/1
```
