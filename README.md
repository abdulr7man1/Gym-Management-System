# Gym Management System

A beginner-friendly REST API for managing gym members, trainers, subscriptions and workouts.

## Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok
- Postman
- H2 for testing

## Features

- Manage trainers and members.
- Assign trainers to members.
- Manage subscriptions and check active and expired subscriptions.
- Prevent overlapping subscriptions.
- Schedule and manage workouts.
- Validate requests and handle exceptions.

## Getting started

1. Clone this repository.
2. Open the project in IntelliJ IDEA and select Java 21.
3. Run `database/create_database.sql` in MySQL.
4. Configure `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` for your local database.
5. Run `mvn spring-boot:run` or start `GymApplication` from IntelliJ.

The API runs at `http://localhost:8080` by default.

## API usage

The main resource paths are `/trainer`, `/member`, `/subscription` and `/workout`. Each provides CRUD endpoints: `/add`, `/getAll`, `/getById?id=`, `/update?id=` and `/delete?id=`.

Import `postman/Gym.postman_collection.json` into Postman for example requests.

## Tests

Run `mvn test` to execute the integration tests using the test profile and H2 database.

## Project structure

The application separates controllers, services, repositories, entities, DTOs and exception handling.
