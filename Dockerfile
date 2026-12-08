FROM maven:3.9.9-eclipse-temurin-24 AS build
WORKDIR /doctor
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:24-jre-alpine
WORKDIR /gateway
COPY --from=build /doctor/target/*.jar doctor.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "doctor.jar"]