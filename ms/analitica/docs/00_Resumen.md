# Analitica — Resumen del microservicio

## Propósito

Consume eventos de audiencia y guarda métricas en PostgreSQL sin bloquear el camino crítico de reproducción (RF-08).

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Runtime | Spring Boot 3 / Java 21 |
| Ejecución | Worker Docker desplegado en Railway |
| Mensajería | RabbitMQ, routing key `reproduccion.progreso` |
| Persistencia | PostgreSQL, esquema `analitica` |
| Build | Maven |

El consumidor tiene una cola durable propia y una DLQ. El evento procesado se guarda en PostgreSQL.
