# syntax=docker/dockerfile:1
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml ./
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q package

FROM public.ecr.aws/lambda/java:21
COPY --from=build /app/target/recomendaciones-svc.jar ${LAMBDA_TASK_ROOT}/lib/recomendaciones-svc.jar
CMD ["cl.duoc.jv0101.streamverse.recomendaciones.RecomendacionHandler::handleRequest"]
