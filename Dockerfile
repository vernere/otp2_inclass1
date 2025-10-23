FROM maven:latest

WORKDIR /app

# Copy the Maven project files
COPY demo/pom.xml /app/
COPY demo/src /app/src

# Build the application
RUN mvn package

# Run the application using the shaded jar
CMD ["java", "-jar", "target/test-shaded.jar"]