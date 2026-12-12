# Variables para CI/CD y Railway

Configura en GitHub (`Settings → Secrets and variables → Actions`):

| Nombre | Tipo | Propósito |
|---|---|---|
| `RAILWAY_TOKEN` | Secret | Autentica Railway CLI para desplegar |
| `RAILWAY_PROJECT_ID` | Variable | Identifica el proyecto Railway de destino |

Las credenciales de PostgreSQL, RabbitMQ y cualquier proveedor de pago o notificaciones se definen en Railway como variables privadas o referencias entre servicios. No las agregues a GitHub Actions ni al repositorio.

El workflow solo despliega desde `main`; para pull requests ejecuta build y pruebas sin contactar Railway.
