# Recomendaciones — Resumen del microservicio (AWS Lambda)

## Propósito

Genera recomendaciones personalizadas de contenido a partir del historial de reproducción de cada usuario (RF-05).

## Contexto

- **Caso**: StreamVerse (Plataforma de streaming de video y música por suscripción)
- **Microservicio**: recomendaciones
- **Tipo**: Función AWS Lambda (serverless, carga intermitente, escala a cero)

## Responsabilidad única (SRP)

Recomendaciones es el único servicio que calcula afinidad por género/contenido. Es una carga de procesamiento por eventos (batch/streaming) que, si viviera dentro de ms-reproduccion, competiría por CPU/memoria con el camino crítico de reproducción y degradaría el rendimiento (RNF-05, inicio de reproducción < 2s).

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Runtime | AWS Lambda (Java 21) |
| Build | Maven + maven-shade-plugin (fat jar) |
| Disparador | Amazon EventBridge (fan-out desde `ms-reproduccion` / `ms-suscripciones` / `ms-catalogo`) |
| Serialización | Jackson (JSON) |
| Infraestructura como código | AWS SAM (`template.yaml`) |
| Contenedores (alternativa) | Docker con imagen base `public.ecr.aws/lambda/java:21` |
