# StreamVerse

Plataforma de streaming (caso de estudio JVY0101 - Java: Diseño y Construcción
de Soluciones nativas en Nube, Duoc UC) basada en microservicios.

- `ms/` - código fuente de los 7 microservicios (4 Spring Boot + 3 AWS Lambda/FaaS)
- `entrega/` - diagramas de arquitectura (C4 + diagrama general en Draw.io para la EFT)
- `infra/` - scripts de Docker Swarm y aprovisionamiento cloud (AWS CLI)
- `.github/workflows/` - pipeline CI/CD

Ver `GUIA_PasoAPaso_StreamVerse.md` para la guía completa del proyecto.

## Flujo de ramas
- `main`: version estable, lista para entregar.
- `develop`: integracion de las features antes de pasar a main.
- `feature/*`: una rama por bloque funcional, con sus propios commits.
