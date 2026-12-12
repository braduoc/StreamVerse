# Usuarios — Despliegue y operación

## Requisitos

- Java 21, Maven 3.9 (build local)
- Docker + Docker Compose (despliegue)

## Ejecución local

```bash
mvn spring-boot:run
```

URLs en `http://localhost:8080`:

| Recurso | URL |
|---------|-----|
| Página de presentación | `/` |
| Swagger UI | `/swagger-ui/index.html` |
| OpenAPI yaml | `/v3/api-docs.yaml` |
| ReDoc | `/redoc.html` |
| H2 Console | `/h2-console` |
| API base | `/api/usuarios` |

## Docker

```bash
docker build -t duoc/jv0101-streamverse-usuarios:1.0.0 .
docker run -p 8080:8080 duoc/jv0101-streamverse-usuarios:1.0.0
```

## Docker Compose

```bash
docker compose up --build
PORT=9090 docker compose up --build   # cambiar puerto host
```

## Despliegue en Railway

Configura un servicio Railway con root directory `ms/usuarios` y el Dockerfile del módulo. Enlázalo a PostgreSQL y asigna `DB_SCHEMA=usuarios`, `SPRING_JPA_HIBERNATE_DDL_AUTO=update` y las variables estándar `SPRING_DATASOURCE_*`. La guía de configuración de variables está en `infra/README.md`.

El servicio expone `/health`; configura esa ruta como health check. Para autenticación JWT/OIDC se debe configurar un proveedor de identidad externo.

## Variables de entorno

| Variable | Defecto | Descripción |
|----------|---------|-------------|
| `PORT` | `8080` | Puerto del servidor |
| `SPRING_DATASOURCE_URL` | H2 en memoria | URL JDBC; en Railway se conecta a PostgreSQL |
| `DB_SCHEMA` | `usuarios` | Esquema aislado del servicio |
