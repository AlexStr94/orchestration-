# ---- Stage 1: Build ----
FROM eclipse-temurin:25-jdk AS build

# Install Maven (latest stable)
RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY pom.xml .
COPY src ./src

RUN mvn -B package -DskipTests

# ---- Stage 2: Runtime ----
FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

CMD ["java", "-jar", "app.jar"]
