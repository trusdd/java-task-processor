# Parallel Task Processor

High-performance async task processor using Java Virtual Threads.

## Technologies
- Java 21
- Spring Boot 3.2
- Virtual Threads (Project Loom)
- ConcurrentHashMap for thread-safe storage

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/process?taskName=X&durationSeconds=Y` | Start async task |
| GET | `/result/{taskId}` | Get task result |
| DELETE | `/cancel/{taskId}` | Cancel running task |
| GET | `/tasks` | List all task IDs |

## Quick Start

### With Maven
```bash
mvn clean package
java -jar target/task-processor-0.0.1-SNAPSHOT.jar