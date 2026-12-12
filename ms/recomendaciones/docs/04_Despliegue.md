# Recomendaciones — Despliegue y operación

## Requisitos

- Java 21, Maven 3.9 o Docker
- RabbitMQ para consumir eventos
- PostgreSQL para persistir afinidades

## Build y ejecución local

```bash
mvn clean verify
docker compose up --build
```

## Railway

Crea un servicio con root directory `ms/recomendaciones` y el Dockerfile del módulo. Enlaza PostgreSQL con `DB_SCHEMA=recomendaciones`, `SPRING_JPA_HIBERNATE_DDL_AUTO=update` y variables `SPRING_DATASOURCE_*`; enlaza RabbitMQ mediante `RABBITMQ_URL`. Configura `/health` como health check.
