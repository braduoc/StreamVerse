# Analitica — Resumen del microservicio (AWS Lambda)

## Propósito

Ingiere eventos de audiencia (reproducciones) al data lake para generar métricas y reportes (RF-08).

## Contexto

- **Caso**: StreamVerse (Plataforma de streaming de video y música por suscripción)
- **Microservicio**: analitica
- **Tipo**: Función AWS Lambda (serverless, carga intermitente, escala a cero)

## Responsabilidad única (SRP)

Analitica es el único servicio que escribe en el data lake de audiencia. Su volumen de datos es masivo (millones de eventos/día) y su consistencia es eventual: se sacrifica deliberadamente inmediatez a cambio de no frenar jamás el camino crítico de reproducción (RNF de escalabilidad de datos, ver GUIA_PasoAPaso_StreamVerse.md, Paso 3).

## Stack tecnológico

| Componente | Tecnología |
|---|---|
| Runtime | AWS Lambda (Java 21) |
| Build | Maven + maven-shade-plugin (fat jar) |
| Disparador | Amazon EventBridge (fan-out desde `ms-reproduccion` / `ms-suscripciones` / `ms-catalogo`) |
| Serialización | Jackson (JSON) |
| Infraestructura como código | AWS SAM (`template.yaml`) |
| Contenedores (alternativa) | Docker con imagen base `public.ecr.aws/lambda/java:21` |
