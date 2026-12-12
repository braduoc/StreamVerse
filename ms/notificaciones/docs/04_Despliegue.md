# Notificaciones — Despliegue y operación

## Requisitos

- Java 21, Maven 3.9 o Docker
- RabbitMQ para consumir eventos
- Proveedor SMTP/API externo para entregar correo o push; el adaptador actual solo registra los envíos

## Build y ejecución local

```bash
mvn clean verify
docker compose up --build
```

## Railway

Crea un servicio con root directory `ms/notificaciones` y el Dockerfile del módulo. Configura `RABBITMQ_URL` y `/health` como health check. Agrega credenciales de un proveedor externo de correo/push solo en las variables privadas de Railway.
