# Use an official OpenJDK runtime as a parent image
FROM eclipse-temurin:21-jre-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the pre-compiled jar file from your build/libs directory into the container
COPY build/libs/Notification-Service-0.0.1-SNAPSHOT.jar notification-app.jar
# Run the jar file when the container starts up
ENTRYPOINT ["java", "-jar", "notification-app.jar"]