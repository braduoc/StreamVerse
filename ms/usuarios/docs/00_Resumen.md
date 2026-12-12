# Usuarios — Resumen del microservicio

## Propósito

Administra la identidad, autenticación y perfiles familiares de los suscriptores (RF-01).

## Contexto

- **Caso**: StreamVerse (Plataforma de streaming de video y música por suscripción)
- **Microservicio**: usuarios
- **Base path**: `/api/usuarios`

## Responsabilidad única (SRP)

Usuarios es el único servicio que puede crear o modificar identidades y perfiles. Un cambio en las reglas de autenticación (por ejemplo, agregar MFA) nunca obliga a tocar Catálogo, Reproducción ni Suscripciones.

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Framework | Spring Boot 3.3 |
| Lenguaje | Java 21 |
| Build | Maven |
| Persistencia local | PostgreSQL en Docker Compose; H2 al ejecutar `mvn spring-boot:run` |
| Persistencia Railway | PostgreSQL, esquema `usuarios` |
| Validación | Bean Validation (`jakarta.validation`) |
| API/Docs | springdoc-openapi — Swagger UI + OpenAPI yaml + ReDoc |
| Calidad | JaCoCo (cobertura de pruebas) |
| Contenedores | Docker + Docker Compose |

## Entradas disponibles desde la web (`/`)

La página raíz presenta el servicio y enlaza Swagger UI, OpenAPI yaml, ReDoc y la consola H2.
