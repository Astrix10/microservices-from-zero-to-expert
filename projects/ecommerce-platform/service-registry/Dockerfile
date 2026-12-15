FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY service-registry/pom.xml service-registry/pom.xml
RUN mvn -B -f service-registry/pom.xml -DskipTests dependency:go-offline
COPY service-registry/src service-registry/src
RUN mvn -B -f service-registry/pom.xml -DskipTests package
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/service-registry/target/service-registry-1.0.0-SNAPSHOT.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]
