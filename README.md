# Smart Expense Tracker API

## Overview

Smart Expense Tracker API is a RESTful web service built using **Spring Boot** that allows users to manage their personal expenses.

The application supports:

* Add a new expense
* View all expenses
* Filter expenses by category
* Calculate total expenses
* Calculate total expenses by category
* Delete an expense

The application uses an **embedded H2 in-memory database**, so no external database installation is required.


## Technology Stack

* Java 21
* Spring Boot 3.5.x
* Spring Data JPA
* H2 Database
* Bean Validation
* Lombok
* Maven
* SpringDoc OpenAPI (Swagger)
* JUnit 5
* Mockito

## Project Structure

src/
 ├── main/
 │    ├── java/
 │    │     ├── controller/
 │    │     ├── service/
 │    │     ├── repository/
 │    │     ├── entity/
 │    │     ├── exception/
 │    │     └── advice/
 │    └── resources/
 │
 └── test/
      └── java/

## Prerequisites

* Java 21
* Maven 3.9+

## Installation

Clone the repository:
git clone <repository-url>

Navigate to the project directory:
cd expense-tracker

Install dependencies:
mvn clean install

## Run the Application

Start the application using:
mvn spring-boot:run

The application starts on:
http://localhost:8080

## Run the Tests

Execute the test suite using:
mvn test

## API Documentation (Swagger)

Once the application is running, Swagger UI is available at:
http://localhost:8080/swagger-ui/index.html

OpenAPI specification:
http://localhost:8080/v3/api-docs

## H2 Database Console

The embedded H2 console can be accessed at:
http://localhost:8080/h2-console

## API Endpoints

| Method | Endpoint                                   | Description                          |
| ------ | ------------------------------------------ | ------------------------------------ |
| POST   |  /api/v1/expenses                          | Create a new expense                 |
| GET    |  /api/v1/expenses                          | Retrieve all expenses                |
| GET    |  /api/v1/expenses?category={category}      | Filter expenses by category          |
| GET    |  /api/v1/expenses/total                    | Calculate total expenses             |
| GET    |  /api/v1/expenses/total?category={category}| Calculate total expenses by category |
| DELETE |  /api/v1/expenses/{id}`                    | Delete an expense                    |


## Design Decisions

* Followed a layered architecture (Controller → Service → Repository).
* Used Spring Data JPA with an embedded H2 database.
* Implemented global exception handling for consistent error responses.
* Added Bean Validation for request validation.
* Included unit and controller tests.
* Documented the API using Swagger/OpenAPI.

## Future Improvements

* Authentication and authorization.
* Pagination and sorting.
* Expense update endpoint.
* Expense search.
* Monthly summary reports.
* Docker support.