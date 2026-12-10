# Catalogo — Contrato de la API REST

## Base

- **Base path**: `/api/contenidos`
- **Formato**: JSON — **Puerto**: 8080 (configurable con `PORT`)

## Recursos

| Método | Ruta | Códigos de estado | Descripción |
|--------|------|-------------------|-------------|
| GET | `/api/contenidos` | 200 | Lista todos los recursos |
| GET | `/api/contenidos/{id}` | 200 / 404 | Obtiene un recurso por id |
| POST | `/api/contenidos` | 201 / 400 | Crea un recurso |
| PUT | `/api/contenidos/{id}` | 200 / 404 / 400 | Actualiza un recurso |
| DELETE | `/api/contenidos/{id}` | 204 / 404 | Elimina un recurso |

## Atributos de un recurso

| Campo | Tipo | Obligatorio | Descripción |
|-------|------|-------------|-------------|
| id | Long | - | Identificador autogenerado |
| titulo | String | Sí | Título del contenido |
| genero | String | No | Género (acción, drama, pop, etc.) |
| tipo | String | No | Tipo (pelicula/serie/documental/cancion) |
| anio | Integer | No | Año de publicación |

## Ejemplos con curl

```bash
curl api/contenidos  # ejecutar junto al host, ver docs/04_Despliegue.md
curl -X POST http://localhost:8080/api/contenidos -H "Content-Type: application/json" -d '{}'
curl http://localhost:8080/api/contenidos
curl http://localhost:8080/api/contenidos/1
curl -X PUT http://localhost:8080/api/contenidos/1 -H "Content-Type: application/json" -d '{}'
curl -X DELETE http://localhost:8080/api/contenidos/1
```
