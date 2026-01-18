FROM eclipse-temurin:21-jdk-alpine

LABEL authors="zheln"

WORKDIR /app

COPY build/libs/booking-app-*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]