# Cultural Center Management System

## 📌 Overview
This project is a Java Spring Boot application designed to manage the activities of a cultural center. It provides RESTful APIs for handling events, reservations, and administrative operations, using a MySQL database for data persistence.

## 🚀 Features
- REST API for managing events, reservations, and related data
- CRUD operations for core entities
- Integration with MySQL database
- Structured backend using Spring Boot
- Modular architecture (controller, service, repository layers)

## 🛠️ Technologies Used
- Java
- Spring Boot
- REST APIs
- MySQL
- Spring Data JPA

## 📂 Project Structure
```bash
.
├── src/
│   ├── controller/    # REST API endpoints
│   ├── service/       # Business logic
│   ├── model/         # Entities
│   └── repository/    # Data access layer
```

## 🔄 How It Works
1. The application starts as a Spring Boot backend service.
2. The client sends HTTP requests to the REST API endpoints.
3. The controller layer receives the requests and maps them to the corresponding operations.
4. The service layer processes the business logic for managing cultural center data.
5. The repository layer interacts with the MySQL database using Spring Data JPA.
6. Data such as events, reservations, and related entities is stored and retrieved from the database.
7. The API returns structured responses back to the client.
