# 📝 Task Management REST API

A Backend service built with **Spring Boot 4.0**, designed to manage daily tasks with a focus on data integrity, clean architecture, and industry-standard RESTful conventions.

## 🛠 Getting Started

### Prerequisites
To build and run this project, you need:
* **Java Development Kit (JDK) 17** or higher.
* **An IDE** (VS Code is recommended).
* **Git** for version control.

### Installation & Running
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/haidy73/TaskManagerAPI.git]
2. **Move into the repo folder**
    ```bash
        cd ./TaskMangerAPI
3. **Build and run the app**
    ```bash
        mvn spring-boot:run

## 🚀 Key Features

* **Full CRUD Implementation:** Standardized endpoints for managing the task lifecycle with proper HTTP status mapping.
* **Data Validation:** Uses `Spring Boot Starter Validation` (@NotBlank, @FutureOrPresent, @Size) to enforce business rules.
* **Global Exception Handling:** Centralized `@RestControllerAdvice` safety net to transform technical exceptions into structured JSON responses.
* **DTO Pattern:** Strict separation between Database Entities and Data Transfer Objects (DTOs) for enhanced security.
* **RESTful Standards:** Implements `201 Created` with Location headers and `204 No Content` for deletions.

## 🛠 Tech Stack

* **Language:** Java 17
* **Framework:** Spring Boot 4.0
* **Data Access:** Spring Data JPA
* **Database:** H2 
* **Build Tool:** Maven

## 🏗 Architectural Highlights

### 1. Centralized Error Mapping
Instead of using repetitive try-catch blocks in controllers, I implemented a `GlobalExceptionHandler`. This ensures that validation errors return a clean `Map<String, String>` of field-specific messages, improving the frontend debugging experience.

### 2. Defensive Design
By leveraging `@Valid` at the Controller level, the application rejects malformed or invalid data (like empty titles or past dates) before it reaches the Service layer, protecting the database state.

## 🛣 API Endpoints

| Method | Endpoint | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| **GET** | `/api/tasks` | Retrieve all tasks | 200 |
| **POST** | `/api/tasks` | Create a new task | 201, 400 |
| **PUT** | `/api/tasks/{id}` | Update existing task | 200, 404, 400 |
| **DELETE** | `/api/tasks/{id}` | Remove a task | 204 |

## ⚙️ Future Enhancements
- [ ] **Security:** Integrate Spring Security for JWT-based Authentication.
- [ ] **Documentation:** Add Swagger/OpenAPI UI for interactive testing.