# StreamVerse — Entrega EP01: Diagramas (C4 + Infraestructura AWS)

Cada `.puml` es el **código fuente** (diagrama como código, versionable en Git) y su `.png` es el renderizado. Generados con PlantUML (ver `herramientas/01-plantUml.md`).

## Índice

| Diagrama | Nivel | Qué muestra | Indicadores que evidencia |
|---|---|---|---|
| [`c4/C4-1-Contexto`](c4/C4-1-Contexto.png) | C4 Nivel 1 | Sistema StreamVerse, el actor Usuario/Suscriptor y 3 sistemas externos (pasarela de pagos, correo/push, CDN) | IE1, IE2 |
| [`c4/C4-2-Contenedores`](c4/C4-2-Contenedores.png) | C4 Nivel 2 | Los 7 microservicios, API Gateway, Service Registry, Circuit Breaker, Cache-Aside, EventBridge, BD por dominio y todos los flujos | IE4, IE5, IE6, IE9, IE10 |
| [`c4/C4-3-FlujoDinamico`](c4/C4-3-FlujoDinamico.png) | Dinámico (secuencia) | Flujo de datos crítico numerado (14 pasos): login → validación de suscripción → catálogo → URL firmada → streaming → eventos async | IE6, IE8 |
| [`infraestructura/Infra-AWS`](infraestructura/Infra-AWS.png) | Despliegue | Infraestructura en AWS con íconos oficiales: edge (Route53/CloudFront/WAF/Shield), VPC con ECS Fargate, serverless, datos, seguridad (rojo) y monitoreo (azul) | IE5, IE6, IE7, IE8 |

## Convención de colores del diagrama de infraestructura

- **Flechas rojas** = puntos de **seguridad** (IE7): Cognito (autenticación), IAM (autorización por rol), KMS (cifrado at-rest), Secrets Manager (credenciales).
- **Flechas azules punteadas** = puntos de **monitoreo** (IE8): X-Ray (trazas del flujo de reproducción), CloudWatch (métricas/alarmas, incluido el lag del bus de eventos como posible cuello de botella), CloudTrail (auditoría).

## Cómo regenerar los PNG

```bash
# requiere: java 17+ y plantuml.jar reciente (>= 1.2024.x, para que la stdlib C4 y AWS incluidas por defecto funcionen)
java -jar plantuml.jar -tpng c4/*.puml infraestructura/*.puml
```

## Trazabilidad requisito → decisión → diagrama

| Requisito del caso | Decisión de arquitectura | Dónde se ve |
|---|---|---|
| RNF-01 Escalabilidad (millones de usuarios simultáneos) | Reproducción y Catálogo escalan independiente en ECS Fargate; contenido servido por CloudFront (edge, no por los microservicios) | Contenedores, Infra-AWS |
| RNF-02 Disponibilidad (reproducción no cae si Suscripciones falla) | Cache-Aside con Redis + Circuit Breaker: Reproducción usa el último estado cacheado si Suscripciones no responde | Contenedores (nota Circuit Breaker), Flujo Dinámico (paso 3-4) |
| RNF-03 Mantenibilidad (despliegue independiente) | Un servicio = un contenedor Fargate/Lambda = una BD propia; nadie lee tablas ajenas | Contenedores |
| RNF-04 Seguridad | Cognito + JWT, URLs firmadas con expiración, cifrado KMS at-rest y TLS en tránsito, PCI aislado en Suscripciones (sin PAN) | Infra-AWS (flechas rojas), Flujo Dinámico (notas rojas) |
| RNF-05 Rendimiento (inicio < 2 s) | Cache-Aside evita ida y vuelta síncrona a Suscripciones en el camino feliz; CDN acerca el contenido | Flujo Dinámico (pasos 3-10) |
| RNF-06 Escalabilidad de datos (millones de eventos/día) | Eventos de reproducción van por SQS+DLQ a EventBridge (fan-out) hacia Analítica/Recomendaciones/Notificaciones sin bloquear al usuario | Contenedores, Flujo Dinámico (pasos 12-14), Infra-AWS (nota "cuello de botella") |
