# Notificaciones — Arquitectura del microservicio

| Componente | Rol |
|---|---|
| `NotificacionesApplication` | Aplicación Spring Boot |
| `NotificacionEventListener` | Consume eventos JSON desde RabbitMQ |
| `NotificacionService` | Valida el evento y construye el mensaje |
| `NotificacionSender` | Abstracción del proveedor de correo/push |
| `LogNotificacionSender` | Adaptador de referencia que registra el envío |

Consume activaciones de suscripción desde la cola durable `streamverse.notificaciones.suscripciones`. Los errores se reintentan hasta tres veces y luego se enrutan a la DLQ. No tiene persistencia propia; requiere un proveedor externo para efectuar envíos reales.
