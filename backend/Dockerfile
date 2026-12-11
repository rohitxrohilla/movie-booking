
# Stage 1: Build
FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /src

# Copy Maven configuration first for dependency caching
COPY pom.xml .

RUN mvn dependency:go-offline

# Copy application source code
COPY src/ ./src/

# Stage 2: Package
FROM build AS publish

RUN mvn clean package -DskipTests


# Stage 3: Final runtime
FROM gcr.io/distroless/java21-debian12:nonroot AS final

WORKDIR /app

COPY --from=publish --chown=65532:65532 \
    /src/target/movie-booking-1.0.0.jar ./app.jar

USER 65532:65532

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
