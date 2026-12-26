FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY services ./services
RUN mvn -B package -DskipTests
FROM eclipse-temurin:17-jre
WORKDIR /app
ARG MODULE
ARG APP_NAME
COPY --from=build /workspace/services/${MODULE}/target/${APP_NAME}-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-XX:MaxRAMPercentage=75.0","-jar","/app/app.jar"]
