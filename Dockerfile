# ---------- BUILD STAGE ----------
FROM maven:3.9-eclipse-temurin-17 AS build

# Create app directory
WORKDIR /app

# Copy Maven config first (for better caching)
COPY pom.xml .
COPY src ./src

# Build the Spring Boot jar
RUN mvn -q -DskipTests package


# ---------- RUNTIME STAGE ----------
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy the built jar from the build stage
# This will grab whatever jar is in target/ (no need to hardcode name)
COPY --from=build /app/target/*.jar app.jar

# Expose the port Spring Boot will run on
EXPOSE 8080

# Run the app
ENTRYPOINT ["java","-jar","app.jar"]
