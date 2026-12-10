# Usuarios — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `UsuarioApplication` | Punto de entrada Spring Boot |
| `controller/UsuarioController.java` | API REST expuesta en `/api/usuarios` |
| `service/UsuarioService.java` | Lógica de negocio y transacciones |
| `repository/UsuarioRepository.java` | Acceso JPA a H2 (local) / Aurora Serverless (SQL) (AWS) |
| `model/Usuario.java` | Entidad de dominio |
| `config/OpenApiConfig.java` | Metadata OpenAPI del servicio |
| `static/index.html` | Página de presentación en `/` |
| `static/redoc.html` | Referencia ReDoc de la API |

## Principios aplicados

- **Responsabilidad Única (SRP)**: un dominio por servicio — ver `docs/00_Resumen.md`.
- **Bajo acoplamiento**: interactúa con otros microservicios por API REST o eventos (EventBridge/SQS), nunca por tablas compartidas.
- **Alta cohesión**: todas sus capacidades pertenecen al mismo dominio de negocio.
- **Mantenibilidad**: código, tests y despliegue independientes del resto de StreamVerse.

## Relación con otros microservicios

`ms-suscripciones` referencia el `usuarioId` para asociar un plan; `ms-reproduccion` referencia el `usuarioId` para el historial. Ninguno de los dos lee la base de datos de Usuarios directamente: siempre vía la API REST expuesta aquí.

## Patrones de diseño (en el contexto del diagrama EP01)

En el diagrama general del caso (`entrega/c4/C4-2-Contenedores.png`) este microservicio participa de:

- **API Gateway**: única puerta de entrada a todos los microservicios.
- **Service Registry (Cloud Map)**: descubrimiento dinámico de instancias.
- **Circuit Breaker**: aislamiento ante la caída de dependencias externas.
- **EventBridge (fan-out)**: comunicación asíncrona de eventos entre servicios.
- **Funciones serverless (AWS Lambda)**: procesamiento eventual (recomendaciones, notificaciones, analítica).

## Diagrama de la API (flujo)

`Cliente/App → API Gateway → UsuarioController → UsuarioService → UsuarioRepository → Base de datos`
