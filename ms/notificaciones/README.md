# Notificaciones (`notificaciones`) — AWS Lambda

Microservicio serverless del caso **StreamVerse** — Evaluación Parcial N°1, JVY0101.

Envía notificaciones de correo y push ante estrenos y cambios de estado de suscripción (RF-07).

- **Tipo**: función AWS Lambda, disparada por Amazon EventBridge
- **Documentación completa**: ver carpeta [`docs/`](docs/00_Resumen.md)
- **Compilar**: `mvn clean package`
- **Desplegar (SAM)**: `sam build && sam deploy --guided`

Ver el diagrama general de arquitectura en `entrega/c4/C4-2-Contenedores.png` del repositorio principal.
