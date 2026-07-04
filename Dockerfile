FROM maven:3.8.5-openjdk-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package

# Switched from alpine to jammy (Ubuntu) which has native, updated cgroup v2 support
FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY --from=builder /app/target/sprdemo.jar /app/sprdemo.jar
ENTRYPOINT ["java","-jar","sprdemo.jar"]
