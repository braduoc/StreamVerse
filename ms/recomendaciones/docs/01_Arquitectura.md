# Recomendaciones — Arquitectura del microservicio

| Componente | Rol |
|---|---|
| `RecomendacionesApplication` | Aplicación Spring Boot |
| `RecomendacionEventListener` | Consume eventos JSON desde RabbitMQ |
| `RecomendacionService` | Calcula las afinidades top por género |
| `JpaRecomendacionRepository` | Actualiza afinidades persistidas |
| `AfinidadJpaRepository` | Acceso JPA a PostgreSQL |

Consume `reproduccion.progreso` en su propia cola durable, separada de Analítica. Los eventos rechazados tras tres intentos se envían a `streamverse.recomendaciones.reproduccion.dlq`. El servicio usa el esquema PostgreSQL `recomendaciones` y expone `/health`.
