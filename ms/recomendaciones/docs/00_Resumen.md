# Recomendaciones — Resumen del microservicio

## Propósito

Calcula afinidades de contenido por género a partir del historial de reproducción (RF-05), sin competir por recursos con la API de reproducción.

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Runtime | Spring Boot 3 / Java 21 |
| Ejecución | Worker Docker desplegado en Railway |
| Mensajería | RabbitMQ, routing key `reproduccion.progreso` |
| Persistencia | PostgreSQL, esquema `recomendaciones` |
| Build | Maven |

La cola del worker es durable e independiente de Analítica, y los mensajes con fallos agotados se conservan en su DLQ.
