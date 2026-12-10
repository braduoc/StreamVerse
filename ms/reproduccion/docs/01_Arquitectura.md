# Reproduccion — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `ReproduccionApplication` | Punto de entrada Spring Boot |
| `controller/ReproduccionController.java` | API REST expuesta en `/api/reproducciones` |
| `service/ReproduccionService.java` | Lógica de negocio y transacciones |
| `repository/ReproduccionRepository.java` | Acceso JPA a H2 (local) / DynamoDB (baja latencia, alta escala) — en este esqueleto se usa H2 por simplicidad local (AWS) |
| `model/Reproduccion.java` | Entidad de dominio |
| `config/OpenApiConfig.java` | Metadata OpenAPI del servicio |
| `static/index.html` | Página de presentación en `/` |
| `static/redoc.html` | Referencia ReDoc de la API |

## Principios aplicados

- **Responsabilidad Única (SRP)**: un dominio por servicio — ver `docs/00_Resumen.md`.
- **Bajo acoplamiento**: interactúa con otros microservicios por API REST o eventos (EventBridge/SQS), nunca por tablas compartidas.
- **Alta cohesión**: todas sus capacidades pertenecen al mismo dominio de negocio.
- **Mantenibilidad**: código, tests y despliegue independientes del resto de StreamVerse.

## Relación con otros microservicios

Llama de forma síncrona (protegida con **Circuit Breaker**) a `ms-catalogo` para validar metadata/derechos, y consulta el estado de suscripción vía **Cache-Aside** (ElastiCache primero; `ms-suscripciones` solo en cache-miss). Publica eventos de progreso de forma **asíncrona** (SQS + EventBridge fan-out) que consumen `ms-recomendaciones`, `ms-notificaciones` y `ms-analitica`, sin bloquear al usuario. Ver `entrega/c4/C4-3-FlujoDinamico.png` para el detalle paso a paso de esta llamada.

## Patrones de diseño (en el contexto del diagrama EP01)

En el diagrama general del caso (`entrega/c4/C4-2-Contenedores.png`) este microservicio participa de:

- **API Gateway**: única puerta de entrada a todos los microservicios.
- **Service Registry (Cloud Map)**: descubrimiento dinámico de instancias.
- **Circuit Breaker**: aislamiento ante la caída de dependencias externas.
- **EventBridge (fan-out)**: comunicación asíncrona de eventos entre servicios.
- **Funciones serverless (AWS Lambda)**: procesamiento eventual (recomendaciones, notificaciones, analítica).

## Diagrama de la API (flujo)

`Cliente/App → API Gateway → ReproduccionController → ReproduccionService → ReproduccionRepository → Base de datos`
