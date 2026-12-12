# Reproduccion — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `ReproduccionApplication` | Punto de entrada Spring Boot |
| `controller/ReproduccionController.java` | API REST expuesta en `/api/reproducciones` |
| `service/ReproduccionService.java` | Lógica de negocio y persistencia |
| `repository/ReproduccionRepository.java` | Acceso JPA al esquema propio `reproduccion` |
| `messaging/RabbitReproduccionPublisher.java` | Publica el progreso en RabbitMQ |
| `model/Reproduccion.java` | Entidad de dominio |

## Relación con otros microservicios

Al crear un registro de progreso, Reproducción publica un mensaje JSON en el exchange `streamverse.events` con routing key `reproduccion.progreso`. Recomendaciones y Analítica tienen colas independientes para procesarlo; el productor no conoce a los consumidores. El género del contenido es opcional para calcular afinidades.

El servicio puede conectarse a Redis y a la red privada Railway, pero el código actual aún no integra Cache-Aside ni configura un Circuit Breaker.
