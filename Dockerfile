FROM maven:3.9.11-eclipse-temurin-21 AS build

LABEL maintainer="Andres Melo"
LABEL description="Microservicios productos e invetario"

WORKDIR /app

COPY . .
RUN mvn clean install -DskipTests -Dfile.encoding=UTF-8

FROM eclipse-temurin:21-jdk-alpine AS products
WORKDIR /app
COPY --from=build /app/products-service/target/products-service-*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]

FROM eclipse-temurin:21-jdk-alpine AS inventory
WORKDIR /app
COPY --from=build /app/inventory-service/target/inventory-service-*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
