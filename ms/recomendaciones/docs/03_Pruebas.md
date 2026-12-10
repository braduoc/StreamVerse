# Recomendaciones — Estrategia de pruebas

## Pruebas unitarias

- **`*ServiceTest`** — prueba la lógica de negocio con Mockito, sin tocar AWS.
- **`*HandlerTest`** — prueba el `RequestHandler` completo con un `Context` simulado (Mockito) y un evento de ejemplo.

## Comandos

```bash
mvn test -q
mvn package -q      # genera el jar desplegable (target/*.jar)
```

## Prueba local del handler (opcional, con AWS SAM CLI)

```bash
sam local invoke -t template.yaml --event events/ejemplo.json
```
