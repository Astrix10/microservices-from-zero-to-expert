FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY customer-service/pom.xml customer-service/pom.xml
RUN mvn -B -f customer-service/pom.xml -DskipTests dependency:go-offline
COPY customer-service/src customer-service/src
RUN mvn -B -f customer-service/pom.xml -DskipTests package
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/customer-service/target/customer-service-1.0.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
