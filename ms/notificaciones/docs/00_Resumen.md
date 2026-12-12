# Notificaciones — Resumen del microservicio

## Propósito

Procesa eventos de suscripción y solicita el envío de alertas de cuenta (RF-07).

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Runtime | Spring Boot 3 / Java 21 |
| Ejecución | Worker Docker desplegado en Railway |
| Mensajería | RabbitMQ, routing key `suscripciones.#` |
| Persistencia | Sin base de datos propia |
| Envío | Adaptador de log de referencia; proveedor de correo/push externo por integrar |
| Build | Maven |

La cola es durable, cuenta con una DLQ y se suscribe solo a eventos de suscripciones.
