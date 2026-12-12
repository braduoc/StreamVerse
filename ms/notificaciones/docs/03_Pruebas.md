# Notificaciones — Pruebas

```bash
mvn clean verify
```

Las pruebas unitarias cubren las reglas del servicio y la deserialización de eventos JSON. Para una prueba integrada con RabbitMQ, inicia `docker compose up --build` desde la raíz.
