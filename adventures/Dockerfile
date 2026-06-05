# Stage 1: Build
#FROM maven:3.9.9-eclipse-temurin-17 AS build
#WORKDIR /app
#
#COPY pom.xml .
#RUN mvn dependency:go-offline -B || true
#
#COPY src ./src
#RUN mvn clean package -DskipTests
#
## Stage 2: Runtime
#FROM eclipse-temurin:17-jre-alpine
#WORKDIR /app
#
## Kopiramo jar
#COPY --from=build /app/target/*.jar app.jar
#
## PORT ZA ADVENTURES
#ENV SERVER_PORT=8084
#EXPOSE 8084
#
#ENTRYPOINT ["java", "-jar", "app.jar"]

# Stage 1: Build
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# 1. Kopiramo i instaliramo shared_module unutar Docker kontejnera
COPY shared_module/pom.xml ./shared_module/
COPY shared_module/src ./shared_module/src/
RUN mvn -f shared_module/pom.xml clean install -DskipTests

# 2. Kopiramo pom.xml i kod od samog adventures servisa
COPY adventures/pom.xml ./adventures/
COPY adventures/src ./adventures/src/

# 3. Pokrecemo gradnju adventures servisa (sada ce uspesno naci shared_module)
WORKDIR /app/adventures
RUN mvn clean package -DskipTests

# Stage 2: Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Kopiramo konacni JAR iz prve faze
COPY --from=build /app/adventures/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]