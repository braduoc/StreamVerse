# Notificaciones — Resumen del microservicio (AWS Lambda)

## Propósito

Envía notificaciones de correo y push ante estrenos y cambios de estado de suscripción (RF-07).

## Contexto

- **Caso**: StreamVerse (Plataforma de streaming de video y música por suscripción)
- **Microservicio**: notificaciones
- **Tipo**: Función AWS Lambda (serverless, carga intermitente, escala a cero)

## Responsabilidad única (SRP)

Notificaciones es el único servicio que sabe cómo redactar y despachar un aviso al usuario. Es stateless y reutilizable: cualquier evento de dominio nuevo (por ejemplo, una futura 'lista de espera agotada') puede notificarse agregando un tipo de evento aquí, sin tocar a quien lo publica.

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Runtime | AWS Lambda (Java 21) |
| Build | Maven + maven-shade-plugin (fat jar) |
| Disparador | Amazon EventBridge (fan-out desde `ms-reproduccion` / `ms-suscripciones` / `ms-catalogo`) |
| Serialización | Jackson (JSON) |
| Infraestructura como código | AWS SAM (`template.yaml`) |
| Contenedores (alternativa) | Docker con imagen base `public.ecr.aws/lambda/java:21` |
