# syntax=docker/dockerfile:1
# ---------- Etapa 1: build (no viaja a la imagen final) ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copiamos solo el pom.xml primero: si el código fuente cambia pero las
# dependencias no, Docker reusa esta capa de la caché y el build es mucho
# más rápido (clave para que el pipeline de CI/CD no tarde minutos de más).
COPY pom.xml ./
RUN mvn -B -q dependency:go-offline

COPY src ./src
RUN mvn -B -q package -DskipTests

# ---------- Etapa 2: runtime (esta es la imagen que se publica) ----------
# jre-alpine en vez de la imagen completa: ~130MB en vez de ~300-450MB.
FROM eclipse-temurin:21-jre-alpine

# Usuario no root: si alguien compromete el proceso Java, no queda con
# privilegios de root dentro del contenedor.
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
WORKDIR /app

COPY --from=build --chown=appuser:appgroup /app/target/*.jar app.jar

USER appuser
EXPOSE 8080

# JAVA_OPTS permite ajustar memoria sin reconstruir la imagen (útil al
# definir límites de recursos en Docker Swarm).
ENV JAVA_OPTS=""

# Verifica que el servidor HTTP responde; Swarm reinicia el contenedor si
# falla varias veces seguidas (restart_policy del compose).
HEALTHCHECK --interval=30s --timeout=3s --start-period=20s --retries=3 \
    CMD wget -q --spider http://localhost:8080/ || exit 1

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
