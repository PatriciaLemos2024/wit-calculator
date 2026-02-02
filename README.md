# Wit Calculator - Microservices with Kafka & Docker

RESTful API that provides the basic functionalities of a calculator

## Project Structure

* rest: The API Gateway module. It receives calculation requests via REST and publishes them to a Kafka topic.
* calculator: The Processing module. It consumes messages from Kafka, performs the mathematical operations, and logs the results.

## Tech Stack

* Java 17 & Spring Boot 3.4.2
* Apache Kafka (Message Broker)
* Docker & Docker Compose (Containerization)
* Maven (Dependency Management)

## How to Run with Docker

To spin up the entire infrastructure, ensure you have Docker installed and run the following command in the root directory:

docker-compose up --build -d

### Exposed Ports:
- REST API: http://localhost:8080
- Kafka Broker: localhost:9092

## API Reference (Endpoints)

You can test the application using your browser or tools like Postman:

- Sum: GET http://localhost:8080/calculator/sum?a=10&b=5
- Subtraction: GET http://localhost:8080/calculator/sub?a=20&b=8
- Multiplication: GET http://localhost:8080/calculator/mul?a=4&b=2.5
- Division: GET http://localhost:8080/calculator/div?a=100&b=3

## Running Tests

To execute the unit tests for the calculation engine:

1. Open your terminal in the calculator folder.
2. Run: mvn test

---
Developed by: Patrícia Lemos
