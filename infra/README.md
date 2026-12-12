# Despliegue en Railway

Railway ejecuta los siete microservicios como servicios Docker independientes. La base local de desarrollo también está disponible con Docker Compose desde la raíz del repositorio.

## Recursos del proyecto

Crea un proyecto Railway y agrega estos servicios:

| Servicio | Tipo | Configuración |
|---|---|---|
| `Postgres` | PostgreSQL | Base de datos compartida; cada microservicio usa un esquema propio |
| `Redis` | Redis | Caché opcional para estado de suscripción |
| `RabbitMQ` | Imagen `rabbitmq:3-management-alpine` | Broker de eventos; asigna un volumen persistente en `/var/lib/rabbitmq` y credenciales privadas |
| `usuarios` | Servicio desde el repositorio | Root directory `ms/usuarios`, Dockerfile `Dockerfile` |
| `catalogo` | Servicio desde el repositorio | Root directory `ms/catalogo`, Dockerfile `Dockerfile` |
| `reproduccion` | Servicio desde el repositorio | Root directory `ms/reproduccion`, Dockerfile `Dockerfile` |
| `suscripciones` | Servicio desde el repositorio | Root directory `ms/suscripciones`, Dockerfile `Dockerfile` |
| `recomendaciones` | Servicio desde el repositorio | Root directory `ms/recomendaciones`, Dockerfile `Dockerfile` |
| `notificaciones` | Servicio desde el repositorio | Root directory `ms/notificaciones`, Dockerfile `Dockerfile` |
| `analitica` | Servicio desde el repositorio | Root directory `ms/analitica`, Dockerfile `Dockerfile` |

En cada servicio de aplicación configura las variables compartidas:

```text
SPRING_DATASOURCE_URL=jdbc:postgresql://${{Postgres.PGHOST}}:${{Postgres.PGPORT}}/${{Postgres.PGDATABASE}}
SPRING_DATASOURCE_DRIVER_CLASS_NAME=org.postgresql.Driver
SPRING_DATASOURCE_USERNAME=${{Postgres.PGUSER}}
SPRING_DATASOURCE_PASSWORD=${{Postgres.PGPASSWORD}}
SPRING_JPA_HIBERNATE_DDL_AUTO=update
```

Define `DB_SCHEMA` por servicio: `usuarios`, `catalogo`, `reproduccion`, `suscripciones`, `recomendaciones` o `analitica`. Las aplicaciones crean el esquema si no existe; no comparten tablas.

En RabbitMQ define `RABBITMQ_DEFAULT_USER` y `RABBITMQ_DEFAULT_PASS` con credenciales seguras y configura `RABBITMQ_URL` en `reproduccion`, `suscripciones`, `recomendaciones`, `notificaciones` y `analitica` con la URL privada AMQP del broker. El broker usa el exchange `streamverse.events`; las colas de consumidores son durables y los mensajes con fallos se enrutan a sus DLQ.

Configura un health check HTTP en `/health` para las siete aplicaciones. Railway provee `PORT`; no lo fijes a un número en el panel.

## Despliegue manual

Instala el CLI de Railway, autentícate y despliega desde la carpeta del servicio:

```bash
cd ms/usuarios
railway up --service usuarios --environment production --project <PROJECT_ID> --ci
```

Repite para cada carpeta y nombre de servicio. Los Dockerfiles compilan la aplicación y ejecutan el JAR empaquetado.

## CI/CD con GitHub Actions

En GitHub configura:

- Secret `RAILWAY_TOKEN`: token de proyecto Railway con permiso de despliegue.
- Variable `RAILWAY_PROJECT_ID`: ID del proyecto Railway.

El workflow ejecuta pruebas para los siete servicios en cada push y pull request. En push a `main`, despliega cada uno en Railway. Los valores de base de datos y broker se mantienen como variables/secretos de Railway, no se copian al workflow.

## Persistencia y servicios externos

- PostgreSQL conserva los datos de los seis servicios con persistencia.
- Redis está disponible para caché; el código actual no configura todavía lecturas/escrituras de caché.
- RabbitMQ reemplaza el bus y las colas anteriores.
- Railway Volumes pueden guardar archivos que requieran persistencia, pero no son una CDN. Para distribución global de video se necesita un proveedor CDN externo.
- La autenticación federada, la pasarela de pago y el envío real de correo/push requieren proveedores externos; Railway aloja las aplicaciones, no reemplaza esos productos especializados.

## Desarrollo local

```bash
docker compose up --build
```

URLs locales: usuarios `:8081`, catálogo `:8082`, reproducción `:8083`, suscripciones `:8084`, recomendaciones `:8085`, notificaciones `:8086`, analítica `:8087`; RabbitMQ Management `:15672`.
