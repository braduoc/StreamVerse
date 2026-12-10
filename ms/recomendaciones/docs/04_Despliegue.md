# Recomendaciones — Despliegue y operación

## Requisitos

- Java 21, Maven 3.9
- (Opcional) AWS SAM CLI para desplegar/probar localmente
- (Opcional) Docker, si se despliega como imagen de contenedor Lambda

## Build

```bash
mvn clean package
# genera target/*.jar (fat jar, listo para subir a Lambda)
```

## Despliegue con AWS SAM

```bash
sam build
sam deploy --guided
```

## Despliegue como imagen de contenedor (alternativa)

```bash
docker build -t duoc/jv0101-streamverse-recomendaciones:1.0.0 .
docker run -p 9000:8080 duoc/jv0101-streamverse-recomendaciones:1.0.0
```

## En AWS (ver entrega/infraestructura/Infra-AWS.png)

Esta función se registra como *target* de una regla de **Amazon EventBridge**, escalando a cero entre invocaciones y activándose solo cuando hay eventos de dominio que procesar — evita pagar por cómputo ocioso, a diferencia de los servicios en ECS Fargate.
