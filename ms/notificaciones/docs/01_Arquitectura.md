# Notificaciones — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `*Handler.java` | Punto de entrada Lambda (`RequestHandler`), recibe el evento de EventBridge |
| `model/` | Clases que representan el evento de entrada |
| `service/` | Lógica de negocio (sin dependencia directa de AWS SDK, testeable en aislamiento) |
| `repository/` | Abstracción de persistencia; implementación en memoria en el esqueleto, sin base de datos propia en AWS |

## Principios aplicados

- **Responsabilidad única (SRP)**: procesa un solo tipo de evento de negocio.
- **Sin estado (stateless)**: no mantiene sesión entre invocaciones; toda dependencia se resuelve en cada invocación.
- **Bajo acoplamiento**: no conoce a los productores del evento; se activa por el bus de eventos (EventBridge), nunca por llamada directa.
- **Serverless por diseño**: la carga es intermitente (picos ligados a reproducción/estrenos), por lo que no se justifica un servicio siempre encendido (ECS Fargate).

## Relación con otros microservicios

Consume eventos publicados de forma asíncrona por `ms-suscripciones` (activación/cancelación) y `ms-catalogo` (nuevo estreno) vía **EventBridge (fan-out)**. Entrega física delegada a Amazon SES (correo) / Firebase FCM vía SNS (push) — sistemas externos del diagrama de Contexto (`entrega/c4/C4-1-Contexto.png`).

## Patrón de diseño aplicado

**EDA (Event-Driven Architecture) con fan-out vía EventBridge**: un mismo evento de dominio (por ejemplo, "progreso de reproducción") es consumido por este servicio junto a otros (Notificaciones, Analítica) sin que el productor (`ms-reproduccion`) conozca ni dependa de sus consumidores. Ver `entrega/c4/C4-2-Contenedores.png`.
