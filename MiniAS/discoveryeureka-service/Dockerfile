# Stage 1: Build
FROM amazoncorretto:21 AS builder
WORKDIR /app

# Copy Gradle root files and modules
COPY gradlew .
COPY gradle/ gradle/
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY . .

# Build explicitly the discoveryeureka-service module
RUN chmod +x gradlew && ./gradlew :discoveryeureka-service:bootJar --no-daemon -x test

# Stage 2: Runtime
FROM amazoncorretto:21-alpine AS runtime
WORKDIR /app

COPY --chown=1001:1001 --from=builder /app/discoveryeureka-service/build/libs/*.jar app.jar

USER 1001
EXPOSE 8761

ENTRYPOINT ["java", \
    "-XX:+UseContainerSupport", \
    "-XX:MaxRAMPercentage=75.0", \
    "-Djava.security.egd=file:/dev/./urandom", \
    "-jar", "app.jar"]
