# Multi-stage build process for Spring Boot Applications

# Stage 1: Build the Application
FROM eclipse-temurin:21-jdk-alpine AS build
# Set the working directory inside the container
WORKDIR /app

# Copy the common parent POM first (for caching layers)
# The path must reference the root directory's pom.xml
COPY ../../pom.xml pom.xml 

# Copy the module's specific pom.xml
COPY pom.xml services/message-producer/pom.xml

# Copy the source code for the producer
COPY src services/message-producer/src

# Use Maven to compile and package only this module
RUN apk add --no-cache maven
RUN mvn clean package -DskipTests -pl services/message-producer -am

# Find the generated JAR file
ARG JAR_FILE=services/message-producer/target/*.jar

# Stage 2: Create the Final Runtime Image
FROM eclipse-temurin:21-jre-alpine
# Set arguments for the JAR file location
ARG JAR_FILE

# Copy the packaged JAR from the build stage
COPY --from=build /app/${JAR_FILE} app.jar

# Set the port defined in docker-compose.yml
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java","-jar","/app.jar"]
