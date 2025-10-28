# Multi-stage build process for Spring Boot Applications

# Stage 1: Build the Application
FROM eclipse-temurin:21-jdk-alpine AS build
# Set the working directory inside the container
WORKDIR /app

# Copy the common parent POM first (for caching layers)
# The path must reference the root directory's pom.xml
COPY ../../pom.xml pom.xml

# Copy the module's specific pom.xml
COPY pom.xml services/message-broker/pom.xml

# Copy the source code for the broker
COPY src services/message-broker/src

# Use Maven to compile and package only this module
# The -pl (projects) and -am (also make) flags ensure only the broker is built efficiently
RUN apk add --no-cache maven
RUN mvn clean package -DskipTests -pl services/message-broker -am

# Find the generated JAR file
ARG JAR_FILE=services/message-broker/target/*.jar

# Stage 2: Create the Final Runtime Image
FROM eclipse-temurin:21-jre-alpine
# Set arguments for the JAR file location
ARG JAR_FILE

# Copy the packaged JAR from the build stage
COPY --from=build /app/${JAR_FILE} app.jar

# Set the port defined in docker-compose.yml
EXPOSE 8081

# Command to run the application
ENTRYPOINT ["java","-jar","/app.jar"]