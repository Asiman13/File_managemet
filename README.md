# Task Management API

A simple RESTful Task Management API built with **Java and Spring Boot**. This project allows users to create, retrieve, delete tasks, and update their task statuses.

## Technologies Used

- **Java** – Main programming language
- **Spring Boot** – Backend application framework
- **Spring Web** – Building RESTful APIs
- **Lombok** – Reducing boilerplate code
- **Jakarta Validation** – Validating incoming request data
- **Maven** – Dependency management and project build
- **Postman** – Testing REST API endpoints

## Features

- Create a new task.
- Retrieve all tasks.
- Retrieve a task by ID.
- Delete a task by ID.
- Update the status of a task.
- Validate incoming request data.
- Use `ResponseEntity` to manage HTTP responses.
- Use constructor injection with Lombok's `@RequiredArgsConstructor`.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create a new task |
| GET | `/` | Get all tasks |
| GET | `/{id}` | Get a task by ID |
| DELETE | `/delete/{id}` | Delete a task |
| PATCH | `/{id}/status` | Update task status |

## HTTP Status Codes

- `200 OK` – Request completed successfully.
- `201 CREATED` – Task created successfully.
- `204 NO CONTENT` – Task deleted successfully.

## Project Structure

```text
src/main/java/com/example/file_management/
│
├── Controller/
│   └── TaskController.java
│
├── Service/
│   └── TaskService.java
│
├── entity/
│   └── task.java
│
└── enums/
    └── TaskStatus.java
```

## Concepts Practiced

- REST API development
- Controller-Service architecture
- Dependency Injection
- Constructor-based injection
- HTTP methods (GET, POST, DELETE, PATCH)
- RequestBody and PathVariable
- ResponseEntity
- Java Collections
- Enum
- Exception handling and validation basics

## Purpose

The purpose of this project is to practice backend development with Spring Boot and understand how to structure a simple REST API using the Controller-Service architecture.
