# Student Management Backend (Java / Spring Boot)

This is a minimal Spring Boot backend for the student-management web app. It provides a small in-memory API for CRUD operations on students.

Prerequisites
- Java 17+ installed
- Maven installed (mvn)

Build and run (PowerShell / Windows):

```powershell
cd backend
mvn clean package
mvn spring-boot:run
```

The app will start on http://localhost:8080 by default. Endpoints:
- GET /api/students
- GET /api/students/{id}
- POST /api/students
- PUT /api/students/{id}
- DELETE /api/students/{id}

Notes
- This uses an in-memory ConcurrentHashMap as storage and is NOT production-ready. It's intended as a local dev stub.
