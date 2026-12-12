# StreamVerse — Diagramas de arquitectura

Los archivos `.puml` y `.drawio` son las fuentes versionables de los diagramas. La arquitectura de despliegue actual usa Railway para ejecutar los siete servicios, PostgreSQL por esquemas, RabbitMQ para eventos y Redis opcional para caché.

## Diagramas

| Diagrama | Nivel | Contenido |
|---|---|---|
| [`c4/C4-1-Contexto.puml`](c4/C4-1-Contexto.puml) | C4 Nivel 1 | StreamVerse y sus integraciones externas (OIDC, pagos, correo/push y CDN) |
| [`c4/C4-2-Contenedores.puml`](c4/C4-2-Contenedores.puml) | C4 Nivel 2 | Los siete servicios, Railway, PostgreSQL, Redis y RabbitMQ |
| [`c4/C4-3-FlujoDinamico.puml`](c4/C4-3-FlujoDinamico.puml) | Dinámico | Inicio de reproducción y publicación asíncrona de eventos |
| [`infraestructura/Infra-Railway.puml`](infraestructura/Infra-Railway.puml) | Despliegue | Aplicaciones Railway y servicios de datos/mensajería |
| [`drawio/StreamVerse-Arquitectura-EFT.drawio`](drawio/StreamVerse-Arquitectura-EFT.drawio) | General | Vista de componentes y sus relaciones |

Para exportar imágenes, abre los archivos `.puml` con PlantUML y el `.drawio` en diagrams.net. Las imágenes de despliegue anteriores se retiraron para no presentar diagramas obsoletos.

## Notas de arquitectura

- Los servicios de aplicación se despliegan independientemente usando su Dockerfile.
- Cada servicio con persistencia usa su propio esquema de PostgreSQL.
- RabbitMQ distribuye los eventos a colas independientes; los workers tienen colas de mensajes fallidos (DLQ).
- Railway no sustituye proveedores de identidad, pago, correo/push ni CDN; esas integraciones siguen siendo externas.
- Redis está disponible en la arquitectura, aunque la integración de caché en el código queda pendiente.
