# Catalogo — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `ContenidoApplication` | Punto de entrada Spring Boot |
| `controller/ContenidoController.java` | API REST expuesta en `/api/contenidos` |
| `service/ContenidoService.java` | Lógica de negocio y transacciones |
| `repository/ContenidoRepository.java` | Acceso JPA al esquema propio `catalogo` |
| `model/Contenido.java` | Entidad de dominio |

## Relación con otros microservicios

`ms-reproduccion` consulta metadatos y derechos mediante la API REST. Cada aplicación despliega por separado en Railway y usa el DNS privado de la plataforma para llamadas internas.

El código actual no publica todavía eventos de estrenos. El fan-out de eventos implementado se limita a progreso de reproducción y activación de suscripciones, mediante RabbitMQ.
