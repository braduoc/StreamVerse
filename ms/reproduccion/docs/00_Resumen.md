# Reproduccion — Resumen del microservicio

## Propósito

Autoriza el inicio de reproducción, genera la URL firmada de contenido y guarda el progreso ('continue watching') (RF-03/RF-04).

## Contexto

- **Caso**: StreamVerse (Plataforma de streaming de video y música por suscripción)
- **Microservicio**: reproduccion
- **Base path**: `/api/reproducciones`

## Responsabilidad única (SRP)

Reproduccion es el servicio más crítico en rendimiento y disponibilidad: es el único que decide si un usuario puede reproducir un título ahora mismo, combinando el estado de suscripción (vía cache) y la metadata del catálogo. Aislarlo permite escalarlo de forma independiente durante estrenos, sin arrastrar al resto del sistema.

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Framework | Spring Boot 3.3 |
| Lenguaje | Java 21 |
| Build | Maven |
| Persistencia local | PostgreSQL en Docker Compose; H2 al ejecutar `mvn spring-boot:run` |
| Persistencia Railway | PostgreSQL, esquema `reproduccion` |
| Eventos | RabbitMQ topic exchange `streamverse.events` |
| Validación | Bean Validation (`jakarta.validation`) |
| API/Docs | springdoc-openapi — Swagger UI + OpenAPI yaml + ReDoc |
| Calidad | JaCoCo (cobertura de pruebas) |
| Contenedores | Docker + Docker Compose |

## Entradas disponibles desde la web (`/`)

La página raíz presenta el servicio y enlaza Swagger UI, OpenAPI yaml, ReDoc y la consola H2.
