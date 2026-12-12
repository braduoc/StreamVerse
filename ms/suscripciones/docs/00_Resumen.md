# Suscripciones — Resumen del microservicio

## Propósito

Administra planes, cobro recurrente y estado de la cuenta de suscripción (RF-06).

## Contexto

- **Caso**: StreamVerse (Plataforma de streaming de video y música por suscripción)
- **Microservicio**: suscripciones
- **Base path**: `/api/suscripciones`

## Responsabilidad única (SRP)

Suscripciones es el único servicio que interactúa con la pasarela de pagos y almacena el estado del plan. Se aísla explícitamente del resto por cumplimiento PCI: ningún dato de tarjeta (PAN) se almacena aquí ni en ningún otro servicio del sistema.

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Framework | Spring Boot 3.3 |
| Lenguaje | Java 21 |
| Build | Maven |
| Persistencia local | PostgreSQL en Docker Compose; H2 al ejecutar `mvn spring-boot:run` |
| Persistencia Railway | PostgreSQL, esquema `suscripciones`; sin PAN almacenado |
| Eventos | RabbitMQ topic exchange `streamverse.events` |
| Validación | Bean Validation (`jakarta.validation`) |
| API/Docs | springdoc-openapi — Swagger UI + OpenAPI yaml + ReDoc |
| Calidad | JaCoCo (cobertura de pruebas) |
| Contenedores | Docker + Docker Compose |

## Entradas disponibles desde la web (`/`)

La página raíz presenta el servicio y enlaza Swagger UI, OpenAPI yaml, ReDoc y la consola H2.
