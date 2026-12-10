# Reproduccion — Estrategia de pruebas

## Pruebas unitarias

- **`ReproduccionServiceTest`** — prueba de servicio con Mockito: listar, obtener, crear, actualizar (presente y ausente) y eliminar (presente y ausente).
- **`ReproduccionControllerTest`** — prueba del contrato HTTP con `MockMvc`: 200/404/201/400/204 en todas las ramas.
- **`OpenApiConfigTest`** — verifica la metadata OpenAPI.

## Comandos

```bash
mvn test -q                 # ejecuta las pruebas unitarias
mvn verify -q               # además genera el reporte de cobertura JaCoCo
open target/site/jacoco/index.html
```
