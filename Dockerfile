FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# 1. Copiar configuración de Gradle y dar permisos
COPY gradlew .
COPY gradle gradle
COPY build.gradle* settings.gradle* ./
RUN chmod +x gradlew

# 2. Descargar y cachear dependencias
RUN --mount=type=cache,target=/root/.gradle ./gradlew dependencies --no-daemon

# 3. Copiar tu código fuente y compilar el JAR (una sola vez)
COPY src src
RUN --mount=type=cache,target=/root/.gradle ./gradlew bootJar --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]