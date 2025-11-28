# Use an official OpenJDK runtime as a parent image
FROM eclipse-temurin:21-jdk

# Set the working directory in the container
WORKDIR /app

# Copy the application JAR file to the container
ADD target/demo.PayrollManagement-0.0.1-SNAPSHOT.jar payroll-management.jar

# Expose the application port (e.g., 8080)
EXPOSE 8077

# Run the JAR file
ENTRYPOINT ["java", "-jar", "payroll-management.jar"]
