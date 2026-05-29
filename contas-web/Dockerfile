# Build stage
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY aplicacoes-financeiras-common ./aplicacoes-financeiras-common
COPY aplicacoes-financeiras-services ./aplicacoes-financeiras-services
COPY contas-web ./contas-web

# Install dependencies and build the specific module
RUN mvn clean install -DskipTests -pl aplicacoes-financeiras-common,aplicacoes-financeiras-services,contas-web -am

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/contas-web/target/contas-web-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
