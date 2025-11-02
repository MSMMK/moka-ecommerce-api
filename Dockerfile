FROM openjdk:21-jdk-slim

WORKDIR /app

# RUN

RUN mvn clean install

COPY target/ecommerce-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
