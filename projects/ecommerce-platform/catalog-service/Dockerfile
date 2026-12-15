FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY catalog-service/pom.xml catalog-service/pom.xml
RUN mvn -B -f catalog-service/pom.xml -DskipTests dependency:go-offline
COPY catalog-service/src catalog-service/src
RUN mvn -B -f catalog-service/pom.xml -DskipTests package
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/catalog-service/target/catalog-service-1.0.0-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
