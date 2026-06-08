# Stage 1: Build
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

COPY shared_module/pom.xml ./shared_module/
COPY shared_module/src ./shared_module/src/
RUN mvn -f shared_module/pom.xml clean install -DskipTests

COPY adventures/pom.xml ./adventures/
COPY adventures/src ./adventures/src/

WORKDIR /app/adventures
RUN mvn clean package -DskipTests

# Stage 2: Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Kopiramo JAR
COPY --from=build /app/adventures/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]