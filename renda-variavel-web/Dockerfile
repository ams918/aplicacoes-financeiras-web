# Build stage
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY aplicacoes-financeiras-common ./aplicacoes-financeiras-common
COPY aplicacoes-financeiras-services ./aplicacoes-financeiras-services
COPY renda-variavel-web ./renda-variavel-web

# Install dependencies and build the specific module
RUN mvn clean install -DskipTests -pl aplicacoes-financeiras-common,aplicacoes-financeiras-services,renda-variavel-web -am

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/renda-variavel-web/target/renda-variavel-web-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
