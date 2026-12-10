# Catalogo — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `ContenidoApplication` | Punto de entrada Spring Boot |
| `controller/ContenidoController.java` | API REST expuesta en `/api/contenidos` |
| `service/ContenidoService.java` | Lógica de negocio y transacciones |
| `repository/ContenidoRepository.java` | Acceso JPA a H2 (local) / Aurora Serverless (SQL), muchas lecturas (AWS) |
| `model/Contenido.java` | Entidad de dominio |
| `config/OpenApiConfig.java` | Metadata OpenAPI del servicio |
| `static/index.html` | Página de presentación en `/` |
| `static/redoc.html` | Referencia ReDoc de la API |

## Principios aplicados

- **Responsabilidad Única (SRP)**: un dominio por servicio — ver `docs/00_Resumen.md`.
- **Bajo acoplamiento**: interactúa con otros microservicios por API REST o eventos (EventBridge/SQS), nunca por tablas compartidas.
- **Alta cohesión**: todas sus capacidades pertenecen al mismo dominio de negocio.
- **Mantenibilidad**: código, tests y despliegue independientes del resto de StreamVerse.

## Relación con otros microservicios

`ms-reproduccion` valida metadata y derechos contra este servicio antes de autorizar la reproducción (llamada síncrona protegida con Circuit Breaker). `ms-notificaciones` consume el evento 'nuevo estreno' publicado por este servicio, sin llamarlo directamente.

## Patrones de diseño (en el contexto del diagrama EP01)

En el diagrama general del caso (`entrega/c4/C4-2-Contenedores.png`) este microservicio participa de:

- **API Gateway**: única puerta de entrada a todos los microservicios.
- **Service Registry (Cloud Map)**: descubrimiento dinámico de instancias.
- **Circuit Breaker**: aislamiento ante la caída de dependencias externas.
- **EventBridge (fan-out)**: comunicación asíncrona de eventos entre servicios.
- **Funciones serverless (AWS Lambda)**: procesamiento eventual (recomendaciones, notificaciones, analítica).

## Diagrama de la API (flujo)

`Cliente/App → API Gateway → ContenidoController → ContenidoService → ContenidoRepository → Base de datos`
