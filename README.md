# Parallel Task Processor

A lightweight Spring Boot application for running asynchronous background tasks using Java Virtual Threads (Project Loom). The project demonstrates how to start tasks concurrently, query their status, cancel them, and list active task identifiers.

[![Java](https://img.shields.io/badge/Java-21-007396?style=for-the-badge&logo=java&logoColor=white)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Virtual Threads](https://img.shields.io/badge/Virtual_Threads-Project_Loom-6A5ACD?style=for-the-badge&logo=java&logoColor=white)](https://openjdk.org/jeps/444)
[![Maven](https://img.shields.io/badge/Maven-Wrapper-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org/)

---

## Overview

This project is a simple but practical example of asynchronous task processing in Java 21 using `Executors.newVirtualThreadPerTaskExecutor()`. It is designed as a small server-side service that accepts task execution requests and manages them in memory.

It is a good example for:

- learning Java 21 virtual threads
- building simple async APIs
- experimenting with task management patterns
- creating a clean Spring Boot demo project

---

## Features

- asynchronous task execution using virtual threads
- task registration with unique ID generation
- result retrieval by task ID
- cancellation of in-flight tasks
- listing all registered task IDs
- simple in-memory task storage
- minimal REST API based on Spring Boot

---

## Tech Stack

- Java 21
- Spring Boot 3.2
- Maven Wrapper
- Virtual Threads / Project Loom
- REST API

---

## Project Structure

```text
java-task-processor/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/demo/task_processor/
│   │   │       ├── TaskController.java
│   │   │       └── TaskProcessorApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/demo/task_processor/
│           └── TaskProcessorApplicationTests.java
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
├── .gitattributes
└── README.md
```

---

## Getting Started

### Prerequisites

- JDK 21+
- Maven (or use the included `mvnw` wrapper)

### Run the application

```bash
git clone https://github.com/trusdd/java-task-processor.git
cd java-task-processor
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application starts on:

```text
http://localhost:8080
```

---

## API Endpoints

### 1) Start a task

```http
POST /process?taskName=X&durationSeconds=Y
```

Example:

```bash
curl -X POST "http://localhost:8080/process?taskName=report&durationSeconds=5"
```

Response:

```text
Task started with ID: <uuid>
```

### 2) Check task result

```http
GET /result/{taskId}
```

Example:

```bash
curl http://localhost:8080/result/<taskId>
```

Possible responses:

- `Task still processing...`
- task result string
- `Task not found`

### 3) Cancel a task

```http
DELETE /cancel/{taskId}
```

Example:

```bash
curl -X DELETE http://localhost:8080/cancel/<taskId>
```

### 4) List all tasks

```http
GET /tasks
```

Example:

```bash
curl http://localhost:8080/tasks
```

---

## Example Flow

```bash
curl -X POST "http://localhost:8080/process?taskName=generate-report&durationSeconds=3"
# => Task started with ID: 123e4567-e89b-12d3-a456-426614174000

curl http://localhost:8080/result/123e4567-e89b-12d3-a456-426614174000
# => Task 'generate-report' completed in 3s
```

---

## Notes

This project intentionally keeps the implementation simple and focused on the core idea: using virtual threads for easy concurrent task execution. It does not include persistent storage or a complex distributed queue, so it is ideal for learning and demo purposes.

If you want, this project can later be extended with:

- database-backed task tracking
- retry policies
- status enum (`PENDING`, `RUNNING`, `COMPLETED`, `FAILED`)
- scheduled jobs
- queue-based processing
- Docker and Kubernetes deployment support

---

## License

This project is currently distributed without a formal license.

---

## Author

Created as a personal Java learning project.
