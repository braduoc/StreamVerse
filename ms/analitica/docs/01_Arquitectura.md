# Analitica — Arquitectura del microservicio

| Componente | Rol |
|---|---|
| `AnaliticaApplication` | Aplicación Spring Boot |
| `AnaliticaEventListener` | Consume JSON desde RabbitMQ |
| `AnaliticaService` | Valida eventos y registra métricas |
| `MetricaRepositoryAdapter` | Persistencia JPA |
| `MetricaJpaRepository` | Acceso a PostgreSQL |

Consume `reproduccion.progreso` en una cola durable propia. Los eventos rechazados tras tres intentos se envían a `streamverse.analitica.reproduccion.dlq`. El servicio usa el esquema PostgreSQL `analitica` y expone `/health` para Railway.
