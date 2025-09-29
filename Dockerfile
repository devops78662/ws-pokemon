# Use Eclipse Temurin JRE 17
FROM eclipse-temurin:17-jre

# Set working directory
WORKDIR /app

# Copy the built JAR from target
COPY target/*.jar app.jar

# Expose application port
EXPOSE 8080

# Run the JAR
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
