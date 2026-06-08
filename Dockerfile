## ── Stage 1: build ──────────────────────────────────────────────────────────
FROM eclipse-temurin:21-jdk AS build

# Устанавливаем Maven
RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Сначала копируем pom.xml для кэширования зависимостей
COPY pom.xml .
RUN mvn -q dependency:go-offline -B

# Копируем исходники и собираем JAR
COPY src ./src
RUN mvn -q package -DskipTests -B

## ── Stage 2: run ────────────────────────────────────────────────────────────
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
