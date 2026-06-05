# Stage 1: Build
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Runtime (Minimalna Alpine slika)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
# Dodajemo curl jer ga tvoj docker-compose koristi za healthcheck
RUN apk add --no-cache curl
COPY --from=build /app/target/*.jar app.jar
ENV SERVER_PORT=8888
EXPOSE 8888
ENTRYPOINT ["java", "-jar", "app.jar"]