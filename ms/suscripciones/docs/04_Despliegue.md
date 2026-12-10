# Suscripciones — Despliegue y operación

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
| API base | `/api/suscripciones` |

## Docker

```bash
docker build -t duoc/jv0101-streamverse-suscripciones:1.0.0 .
docker run -p 8080:8080 duoc/jv0101-streamverse-suscripciones:1.0.0
```

## Docker Compose

```bash
docker compose up --build
PORT=9090 docker compose up --build   # cambiar puerto host
```

## Despliegue en AWS (ver entrega/infraestructura/Infra-AWS.png)

En producción este servicio corre en **ECS Fargate**, se descubre vía **Cloud Map** (Service Registry), y persiste en **Aurora Serverless (SQL), sin PAN almacenado — tokenización delegada a la pasarela de pagos** en vez de H2. El API Gateway enruta las peticiones autenticadas (Cognito/JWT) hacia este servicio.

## Variables de entorno

| Variable | Defecto | Descripción |
|----------|---------|-------------|
| `PORT` | `8080` | Puerto del servidor y mapeo del contenedor |
