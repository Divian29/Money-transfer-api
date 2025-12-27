## Money Transfer Service

This is a Spring Boot application that simulates money transfer operations
between bank accounts. It supports transfer processing, transaction querying,
commission calculation, and daily transaction summaries.

## Features

- REST API to process money transfers
- Transaction fee and commission calculation
- Transaction filtering by status, account number, and date range
- Daily transaction summary generation
- Scheduled jobs for commission processing and daily summaries
- Automated unit tests


## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
-  PostgreSQL (depending on configuration)
- Maven
- JUnit 5 & Mockito

## How to Run

1. Clone the repository
2. Build the project:
   mvn clean install
3. Run the application:
   mvn spring-boot:run
4. The application starts on:
   http://localhost:8080


## API Endpoints

POST /api/transfers
GET  /api/transactions
GET  /api/transactions/summary?date=yyyy-MM-dd

