# Use an official OpenJDK runtime as a parent image
FROM eclipse-temurin:21-jdk

# Set the working directory in the container
WORKDIR /app

# Copy the application JAR file to the container
ADD target/demo.EmployeeManagement-0.0.1-SNAPSHOT.jar employee-management.jar

# Expose the application port (e.g., 8080)
EXPOSE 8097

# Run the JAR file
ENTRYPOINT ["java", "-jar", "employee-management.jar"]
