# Estágio 1: Build da aplicação (pode ser feito fora, mas aqui é mais limpo)
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Estágio 2: Execução
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /app/calculator/target/*.jar calculator.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "calculator.jar"]