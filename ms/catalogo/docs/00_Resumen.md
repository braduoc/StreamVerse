# Catalogo — Resumen del microservicio

## Propósito

Administra la búsqueda y los metadatos del catálogo de video y música (RF-02).

## Contexto

- **Caso**: StreamVerse (Plataforma de streaming de video y música por suscripción)
- **Microservicio**: catalogo
- **Base path**: `/api/contenidos`

## Responsabilidad única (SRP)

Catalogo es el único servicio que conoce los metadatos de cada título (nombre, género, año, tipo). Agregar un nuevo género o tipo de contenido no requiere tocar Reproducción, Suscripciones ni Usuarios.

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Framework | Spring Boot 3.3 |
| Lenguaje | Java 21 |
| Build | Maven |
| Persistencia (local/skeleton) | Spring Data JPA + H2 (in-memory) |
| Persistencia (AWS, ver Infra-AWS.png) | Aurora Serverless (SQL), muchas lecturas |
| Validación | Bean Validation (`jakarta.validation`) |
| API/Docs | springdoc-openapi — Swagger UI + OpenAPI yaml + ReDoc |
| Calidad | JaCoCo (cobertura de pruebas) |
| Contenedores | Docker + Docker Compose |

## Entradas disponibles desde la web (`/`)

La página raíz presenta el servicio y enlaza Swagger UI, OpenAPI yaml, ReDoc y la consola H2.
