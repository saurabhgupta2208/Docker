# ─────────────────────────────────────────────
# Stage 1: Build
# ─────────────────────────────────────────────
FROM amazoncorretto:21 AS builder

WORKDIR /app

# Copy Gradle wrapper and dependency files first (layer caching)
COPY gradlew .
COPY gradle/ gradle/
COPY build.gradle.kts .
COPY settings.gradle.kts .


# Make gradlew executable and pre-download dependencies
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon

# Copy source and build
COPY src/ src/
RUN ./gradlew bootJar --no-daemon -x test

# ─────────────────────────────────────────────
# Stage 2: Runtime
# ─────────────────────────────────────────────
FROM amazoncorretto:21-alpine AS runtime

WORKDIR /app

# Copy the JAR and assign ownership to non-root UID 1001 (no shadow-utils needed)
COPY --chown=1001:1001 --from=builder /app/build/libs/*.jar pmexporter.jar

# Run as non-root numeric UID (works on any Linux base without groupadd/useradd)
USER 1001

EXPOSE 8082

# JVM tuning for containers
ENTRYPOINT ["java", \
    "-XX:+UseContainerSupport", \
    "-XX:MaxRAMPercentage=75.0", \
    "-Djava.security.egd=file:/dev/./urandom", \
    "-jar", "pmexporter.jar"]
