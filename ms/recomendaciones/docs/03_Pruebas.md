# Recomendaciones — Pruebas

```bash
mvn clean verify
```

Las pruebas unitarias cubren el cálculo de afinidades y el consumo de un mensaje JSON. Para ejecutar el worker contra RabbitMQ y PostgreSQL locales, inicia `docker compose up --build` desde la raíz.
