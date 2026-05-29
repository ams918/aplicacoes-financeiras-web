# Build stage
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY aplicacoes-financeiras-common ./aplicacoes-financeiras-common
COPY aplicacoes-financeiras-services ./aplicacoes-financeiras-services
COPY duplicata-message ./duplicata-message

# Install dependencies and build the specific module
RUN mvn clean install -DskipTests -pl aplicacoes-financeiras-common,aplicacoes-financeiras-services,duplicata-message -am

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/duplicata-message/target/duplicata-message-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
