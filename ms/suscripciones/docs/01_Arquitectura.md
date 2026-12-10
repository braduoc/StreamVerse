# Suscripciones — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `SuscripcionApplication` | Punto de entrada Spring Boot |
| `controller/SuscripcionController.java` | API REST expuesta en `/api/suscripciones` |
| `service/SuscripcionService.java` | Lógica de negocio y transacciones |
| `repository/SuscripcionRepository.java` | Acceso JPA a H2 (local) / Aurora Serverless (SQL), sin PAN almacenado — tokenización delegada a la pasarela de pagos (AWS) |
| `model/Suscripcion.java` | Entidad de dominio |
| `config/OpenApiConfig.java` | Metadata OpenAPI del servicio |
| `static/index.html` | Página de presentación en `/` |
| `static/redoc.html` | Referencia ReDoc de la API |

## Principios aplicados

- **Responsabilidad Única (SRP)**: un dominio por servicio — ver `docs/00_Resumen.md`.
- **Bajo acoplamiento**: interactúa con otros microservicios por API REST o eventos (EventBridge/SQS), nunca por tablas compartidas.
- **Alta cohesión**: todas sus capacidades pertenecen al mismo dominio de negocio.
- **Mantenibilidad**: código, tests y despliegue independientes del resto de StreamVerse.

## Relación con otros microservicios

Publica eventos de 'suscripción activada/cancelada' de forma **asíncrona** hacia `ms-notificaciones` vía EventBridge. `ms-reproduccion` consulta su estado, pero preferentemente a través de **ElastiCache (Cache-Aside)** para no acoplar la disponibilidad de la reproducción a la de este servicio — si Suscripciones cae, Reproducción sigue operando con el último estado cacheado. Ver `entrega/c4/C4-2-Contenedores.png`.

## Patrones de diseño (en el contexto del diagrama EP01)

En el diagrama general del caso (`entrega/c4/C4-2-Contenedores.png`) este microservicio participa de:

- **API Gateway**: única puerta de entrada a todos los microservicios.
- **Service Registry (Cloud Map)**: descubrimiento dinámico de instancias.
- **Circuit Breaker**: aislamiento ante la caída de dependencias externas.
- **EventBridge (fan-out)**: comunicación asíncrona de eventos entre servicios.
- **Funciones serverless (AWS Lambda)**: procesamiento eventual (recomendaciones, notificaciones, analítica).

## Diagrama de la API (flujo)

`Cliente/App → API Gateway → SuscripcionController → SuscripcionService → SuscripcionRepository → Base de datos`
