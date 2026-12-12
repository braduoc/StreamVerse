# Suscripciones — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `SuscripcionApplication` | Punto de entrada Spring Boot |
| `controller/SuscripcionController.java` | API REST expuesta en `/api/suscripciones` |
| `service/SuscripcionService.java` | Lógica de negocio y transacciones |
| `repository/SuscripcionRepository.java` | Acceso JPA al esquema propio `suscripciones` |
| `messaging/RabbitEventoPublisher.java` | Publica la activación del plan |
| `model/Suscripcion.java` | Entidad de dominio |

Suscripciones persiste primero el plan y luego publica `SUSCRIPCION_ACTIVADA` en el exchange `streamverse.events` con routing key `suscripciones.activada`. Notificaciones lo recibe por su propia cola. Nunca se almacenan datos de tarjeta (PAN); los cobros se delegan a un proveedor de pagos externo.

Railway da conectividad privada entre servicios. Redis está disponible para caché, aunque la integración Cache-Aside no está implementada aún.
