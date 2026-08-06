# ThreadBoost 🚀

A Spring Boot application that demonstrates the difference between Blocking and Non-Blocking execution using Java Multithreading and ExecutorService.

## 📌 Overview

ThreadBoost compares two approaches to task execution:

- Blocking Execution – Tasks run sequentially, one after another.
- Non-Blocking Execution – Tasks run concurrently using a Fixed Thread Pool, improving responsiveness.

This project helps beginners understand how multithreading can improve application performance.

## ✨ Features

- Compare Blocking vs Non-Blocking execution
- Fixed Thread Pool using ExecutorService
- REST APIs for testing
- Simple and beginner-friendly code structure
- Demonstrates concurrent task execution

## 🛠️ Tech Stack

- Java
- Spring Boot
- Maven
- REST API
- ExecutorService
- Java Multithreading

## 📂 Project Structure

```
threadboost
├── config
│   └── ExecutorConfig.java
├── controller
│   └── TaskController.java
├── service
│   └── TaskService.java
└── ThreadBoostApplication.java
```

## 🚀 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/blocking` | Executes tasks sequentially (Blocking) |
| GET | `/nonblocking` | Executes tasks concurrently (Non-Blocking) |

## ⚙️ How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Run `ThreadBoostApplication.java`.
4. Open Postman or a web browser.
5. Test the APIs:

```
GET http://localhost:8080/blocking
```

```
GET http://localhost:8080/nonblocking
```

## 📖 Learning Outcomes

After exploring this project, you will understand:

- Blocking vs Non-Blocking execution
- Java Multithreading basics
- ExecutorService
- Fixed Thread Pool
- Concurrent task execution in Spring Boot

## 🔮 Future Enhancements

- Implement CompletableFuture
- Add @Async support
- Custom ThreadPoolExecutor
- Logging using SLF4J
- Global Exception Handling

## 👨‍💻 Author

Shubham Sen
