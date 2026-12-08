# Day 5: the recipe that turns our Spring Boot app into a container image.
# Two stages: a big "kitchen" to build the jar, and a small "lunch box" to run it.

# ---------- Stage 1: build (has Maven + full JDK) ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy only pom.xml first, so dependencies are cached as their own layer.
# Change Java code and Docker reuses this layer instead of downloading again.
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Now copy the code and build the jar. Tests run in GitHub Actions, not here.
COPY src ./src
RUN mvn -B -q package -DskipTests

# ---------- Stage 2: run (only a Java runtime + our jar) ----------
FROM eclipse-temurin:17-jre
WORKDIR /app

# Links the image on ghcr.io to this repo (so the repo's workflows can pull it).
LABEL org.opencontainers.image.source="https://github.com/hintonailabs/fdp-sandbox"

# Don't run as root inside the container.
RUN useradd --system --uid 1001 appuser
USER appuser

COPY --from=build /app/target/fdp-sandbox-1.0.0.jar app.jar

# The app listens on 8080 inside the container (see application.properties).
EXPOSE 8080

# Use at most 75% of the container's memory for the Java heap.
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
