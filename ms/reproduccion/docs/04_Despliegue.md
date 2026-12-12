# Reproduccion — Despliegue y operación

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
| API base | `/api/reproducciones` |

## Docker

```bash
docker build -t duoc/jv0101-streamverse-reproduccion:1.0.0 .
docker run -p 8080:8080 duoc/jv0101-streamverse-reproduccion:1.0.0
```

## Docker Compose

```bash
docker compose up --build
PORT=9090 docker compose up --build   # cambiar puerto host
```

## Despliegue en Railway

Configura un servicio Railway con root directory `ms/reproduccion` y el Dockerfile del módulo. Enlázalo a PostgreSQL (`DB_SCHEMA=reproduccion`) y a RabbitMQ (`RABBITMQ_URL`); asigna también `SPRING_JPA_HIBERNATE_DDL_AUTO=update` y las variables `SPRING_DATASOURCE_*`. Consulta `infra/README.md` para los valores compartidos.

El servicio expone `/health`. Actualmente Redis está disponible como recurso del proyecto, pero el código aún no implementa la caché. Los eventos de progreso se publican en RabbitMQ.

## Variables de entorno

| Variable | Defecto | Descripción |
|----------|---------|-------------|
| `PORT` | `8080` | Puerto del servidor |
| `SPRING_DATASOURCE_URL` | H2 en memoria | URL JDBC de PostgreSQL en Railway |
| `DB_SCHEMA` | `reproduccion` | Esquema aislado del servicio |
| `RABBITMQ_URL` | AMQP local | URL del broker |
