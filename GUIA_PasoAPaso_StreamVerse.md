# StreamVerse — Guía paso a paso (aplicando el método del profe a TU caso)

Esto sigue exactamente la misma ruta que el PDF `00_PasoAPaso.pdf` (TicketWave), pero resuelta para tu caso. Te sirve para **entender** (no solo copiar) y para responder preguntas del docente en el video.

---

## Paso 0 — El negocio, antes de tocar tecnología

**StreamVerse** es un servicio de streaming de video/música por suscripción (B2C). Gana dinero con suscripciones mensuales recurrentes (Básico/Estándar/Premium).

**Proceso de valor:** explorar catálogo → reproducir contenido → (en paralelo) pagar suscripción → generar recomendaciones y métricas.

**Riesgos del negocio** (lo que justifica cada decisión después):

| Riesgo | Consecuencia |
|---|---|
| Millones de usuarios reproduciendo a la vez (estrenos, prime time) | Buffering, caídas → fuga de suscriptores |
| Cobro de suscripción falla o se cae | Pérdida de ingresos recurrentes, mala experiencia |
| Reproducción depende de que Suscripciones esté siempre arriba | Si Suscripciones cae, NADIE puede ver nada (esto es un riesgo real de acoplamiento) |
| Fuga o robo de datos de pago | Multas PCI, pérdida de confianza |
| Contenido pirateado vía URLs de streaming compartidas | Pérdida de ingresos, reclamos de estudios |

Regla: si una decisión de diagrama no responde a uno de estos riesgos o a un RF/RNF, no debería estar.

---

## Paso 1 — Actores (quién toca el sistema)

A diferencia de TicketWave (que tenía 3 actores humanos), StreamVerse es **puramente B2C**: no hay "organizador" ni "personal en terreno". Por eso el contexto es más simple:

| Actor | Qué hace | Canal | Tipo |
|---|---|---|---|
| Usuario / Suscriptor | Busca contenido, reproduce, administra perfiles familiares, se suscribe/cancela | App móvil / Smart TV / Web | Humano, principal |
| Pasarela de pagos | Cobra recurrente, confirma por webhook | API REST | Sistema externo |
| Servidor de correo/push | Entrega recordatorios y alertas | SMTP/API | Sistema externo |

**Por qué no inventamos más actores:** el caso no menciona un "back office" de carga de contenido con sus propios requisitos (RF), así que agregarlo sería "adorno" — inventar sin base en el caso, que es justamente lo que el método prohíbe (regla IE1 del PDF del profe: "nada inventado").

---

## Paso 2 — Requisitos funcionales (RF), ya agrupados por dominio

Estos ya vienen dados en tu caso (`00_PresentacionEmpresa.md`), agrupados por dominio — eso es clave porque **cada dominio se vuelve candidato a microservicio**:

| RF | Requisito | Dominio |
|---|---|---|
| RF-01 | Registrar usuario, autenticarse, perfiles familiares | Usuarios |
| RF-02 | Explorar/buscar catálogo | Catálogo |
| RF-03 | Reproducir con calidad adaptativa | Reproducción |
| RF-04 | Continue watching | Reproducción |
| RF-05 | Recomendaciones personalizadas | Recomendaciones |
| RF-06 | Suscribirse/renovar/cancelar | Suscripciones |
| RF-07 | Notificar estrenos | Notificaciones |
| RF-08 | Métricas de audiencia | Analítica |

**Invariante de negocio a cazar:** "la reproducción no puede depender 100% de que Suscripciones esté arriba" (esto no es un RF explícito, sino que se deduce de RNF-02). Este invariante es el que **obliga** al patrón Cache-Aside que ves en el diagrama de Contenedores.

---

## Paso 3 — Requisitos no funcionales (RNF), con métrica verificable

| Atributo | Escenario disparador | Métrica |
|---|---|---|
| Escalabilidad | Estreno en horario prime | Escalar Reproducción/Catálogo horizontalmente ante millones de usuarios |
| Disponibilidad | Falla el servicio de Suscripciones | Reproducción sigue funcionando; 99,9% en reproducción |
| Rendimiento | Usuario presiona play | Inicio de reproducción < 2 s |
| Mantenibilidad | Cambian reglas de catálogo/estrenos | Despliegue independiente, sin downtime |
| Seguridad | Intento de compartir/reusar una URL de contenido | URLs firmadas con expiración; sin PAN almacenado |
| Escalabilidad de datos | Millones de eventos de reproducción/día | Ingesta sin afectar la operación (vía colas) |

**Priorización (para el video, IE2):** Escalabilidad y disponibilidad de Reproducción dominan (es lo que genera y protege el ingreso recurrente); Mantenibilidad habilita evolución de catálogo sin parar el servicio; Analítica se sacrifica a consistencia eventual (no bloquea nada).

---

## Paso 4 — Seguridad (STRIDE ligero)

| STRIDE | Dónde | Contramedida |
|---|---|---|
| Spoofing | Login | Cognito + JWT firmado |
| Tampering | URL de contenido | Firma con expiración (no se puede alterar la fecha de vencimiento) |
| Repudiation | Cobros de suscripción | CloudTrail + logs inmutables |
| Information disclosure | Datos de pago y perfiles | KMS at-rest + TLS en tránsito; PAN nunca se almacena (tokenización en pasarela) |
| Denial of Service | Estrenos con pico de tráfico | WAF + Shield + throttling en API Gateway |
| Elevation of privilege | Perfiles familiares (control parental) | Autorización por claims/rol en JWT |

Esto es lo que ves marcado en **rojo** en el diagrama de infraestructura.

---

## Paso 5 — De 7 dominios a 7 microservicios (¿por qué estos y no otros?)

Pregunta guía: **"si esta regla cambiara mañana, ¿qué más tendría que cambiar?"**

| # | Servicio | Por qué es un servicio aparte |
|---|---|---|
| 1 | ms-usuarios | Cambios de identidad/MFA no deben tocar reproducción ni pagos |
| 2 | ms-catalogo | Se actualiza a un ritmo distinto (nuevos títulos) que el resto; alto volumen de lecturas |
| 3 | ms-reproduccion | El dominio más crítico de rendimiento; debe escalar solo, y sobrevivir a fallas de otros servicios |
| 4 | ms-suscripciones | Datos de pago sensibles (PCI); aislar reduce el radio de auditoría/cumplimiento |
| 5 | ms-recomendaciones | Procesamiento pesado (batch/streaming) que no debe competir por recursos con reproducción |
| 6 | ms-notificaciones | Stateless, reusable desde cualquier evento, sin BD propia |
| 7 | ms-analitica | Volumen masivo de datos; debe ir por colas para no frenar la venta/reproducción |

**¿Por qué microservicios y no monolito?** (esto es literalmente IE3 de la pauta, prepáralo bien):
1. El pico de tráfico exige escalar solo 2-3 componentes (Reproducción, Catálogo), no todo el sistema — un monolito escalaría todo junto, encareciendo la operación.
2. Suscripciones/pagos se aísla por cumplimiento PCI — en un monolito, una brecha en cualquier módulo expone los datos de pago.
3. Recomendaciones/Analítica son cargas por lotes que, si vivieran en el mismo proceso que Reproducción, competirían por CPU/memoria y degradarían el streaming.
4. Equipos paralelos: catálogo, reproducción y suscripciones pueden desplegarse sin coordinarse.

**Checklist de validación** (igual que en el ejemplo): cada servicio con su propia BD ✔ / nadie lee tablas ajenas ✔ / todos desplegables sin coordinación ✔.

---

## Paso 6 — Comunicación entre servicios

Regla base: **síncrono solo si la respuesta es necesaria para seguir; asíncrono para todo lo demás.**

| Interacción | Modo | Por qué |
|---|---|---|
| Reproducción → Catálogo | Síncrono + Circuit Breaker | Necesito la metadata/derechos antes de generar la URL, pero debo degradarme si Catálogo cae |
| Reproducción → Suscripciones (vía Cache-Aside) | Síncrono solo en cache-miss + Circuit Breaker | El estado de suscripción cacheado evita que una falla de Suscripciones tumbe la reproducción (resuelve el riesgo del Paso 0) |
| Reproducción → eventos de progreso | Asíncrono (SQS + DLQ) | El usuario no debe esperar a que se registre "continue watching" para seguir viendo |
| Eventos → Recomendaciones/Notificaciones/Analítica | Asíncrono (EventBridge, fan-out) | Un evento, N consumidores; agregar un consumidor nuevo no obliga a tocar el productor |

**Patrones que debes nombrar en el video (IE5):** API Gateway, Service Registry (Cloud Map), Circuit Breaker (Resilience4j), Cache-Aside (ElastiCache), EDA/fan-out (EventBridge).

---

## Paso 7 — Stack por servicio

| Servicio | Runtime | BD | Por qué |
|---|---|---|---|
| ms-usuarios | ECS Fargate | Aurora Serverless | CRUD transaccional clásico |
| ms-catalogo | ECS Fargate | Aurora Serverless | Muchas lecturas, consistencia moderada |
| ms-reproduccion | ECS Fargate | DynamoDB | Continue watching necesita baja latencia a escala masiva |
| ms-suscripciones | ECS Fargate | Aurora Serverless | Transaccional, aislado por PCI |
| ms-recomendaciones | Lambda | S3 (data lake) | Carga intermitente, no justifica un servidor siempre encendido |
| ms-notificaciones | Lambda | Sin BD propia | Stateless, solo consume eventos y envía |
| ms-analitica | Lambda + Athena | S3 (data lake) | Igual que recomendaciones: serverless escala a cero entre reportes |

**Regla transversal:** los servicios en Fargate comparten stack (Java 21 + Spring Boot 3), la diferencia está en la base de datos, que es donde manda el dominio.

---

## Cómo se conecta todo con la pauta de evaluación

- **IE1/IE2** (requisitos y prioridad) → Pasos 2 y 3 de esta guía.
- **IE3** (por qué microservicios) → Paso 5, sección "¿por qué microservicios?".
- **IE4** (diagrama general claro) → `C4-2-Contenedores.png`.
- **IE5** (patrones) → Paso 6 + lo marcado explícitamente en `C4-2-Contenedores.png`.
- **IE6** (flujos de comunicación + tecnologías) → `C4-2-Contenedores.png` + `C4-3-FlujoDinamico.png`.
- **IE7** (seguridad) → Paso 4 + flechas rojas en `Infra-AWS.png`.
- **IE8** (flujos de datos críticos, cuellos de botella, monitoreo) → `C4-3-FlujoDinamico.png` + flechas azules en `Infra-AWS.png`.
- **IE9/IE10** (SRP y bajo acoplamiento) → Paso 5 (tabla de servicios) + Paso 6 (por qué es asíncrono casi todo).
- **IE11** (división lógica y por qué responde a escalabilidad/seguridad/mantenibilidad) → junta Pasos 3, 4 y 5.
