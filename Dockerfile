# Use lightweight Java image
FROM openjdk:21-jdk-slim

# Set working directory inside container
WORKDIR /app

# Copy jar from target folder
COPY target/studentservice-0.0.1-SNAPSHOT.jar app.jar

# Expose application port
EXPOSE 8080

# Run Spring Boot app
ENTRYPOINT ["java","-jar","app.jar"]