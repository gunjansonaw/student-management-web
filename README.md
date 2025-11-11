# student-management-web

Small student management web app (frontend + Java backend). This repository contains a static frontend and a minimal Java / Spring Boot backend used as a local dev API.

Repository layout

- `backend/` — minimal Spring Boot backend (Java 17, Maven). Provides a small in-memory REST API under `/api/students`.
- `frontend/` — static files (`index.html`, `script.js`, `style.css`) for the UI.

Prerequisites

- Java 17+ (for backend)
- Maven (mvn) for building the backend, or install the Maven Wrapper if you prefer
- Python 3 (optional) or any static file server to serve the frontend during development

Run the backend (PowerShell)

1. Open PowerShell and go to the backend folder:

```powershell
cd d:\student-management-web\backend
```

2. Build and run with Maven:

```powershell
mvn clean package
mvn spring-boot:run
```

Or run the generated jar:

```powershell
java -jar target\student-management-backend-0.0.1-SNAPSHOT.jar
```

The backend will start on http://localhost:8080 by default.

Run the frontend (static files)

Serve the `frontend/` folder with a simple static server so browser fetches to the backend work properly:

```powershell
cd d:\student-management-web\frontend
# Using Python 3
python -m http.server 5500

# Then open http://localhost:5500 in your browser
```

If you prefer a different tool to serve static files (VS Code Live Server, `http-server` from npm, etc.) that's fine.

API (backend)

Base URL: http://localhost:8080/api/students

- GET /api/students — list all students
- GET /api/students/{id} — get a single student
- POST /api/students — create a student (JSON body)
- PUT /api/students/{id} — update a student (JSON body)
- DELETE /api/students/{id} — remove a student

Sample requests

PowerShell (Invoke-RestMethod):

```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/students -Method Get

# Create a student
Invoke-RestMethod -Uri http://localhost:8080/api/students -Method Post -Body (@{name='Bob'; age=22; email='bob@example.com'} | ConvertTo-Json) -ContentType 'application/json'
```

curl example:

```powershell
curl -X GET http://localhost:8080/api/students
```

Notes

- The backend uses an in-memory `ConcurrentHashMap` as storage — data is lost when the app restarts. It's a local dev stub only.
- If you intend to run frontend and backend on different origins, you may need to enable CORS on the backend or serve the frontend from the same origin.

Next steps / suggestions

- Add a Maven Wrapper (`mvnw`) so contributors without Maven installed can still build the backend easily.
- Add basic validation to API requests and small integration tests.
- Replace in-memory store with H2 (dev) or a persistent DB for real usage.

Troubleshooting

- If `mvn` is not recognized, install Maven or add it to your PATH. On Windows you can follow Maven installation docs or use SDKMAN (on WSL) or install via package manager.
- If frontend fetches fail due to CORS, either enable CORS in the Spring Boot backend or serve the frontend from the same host/port.

Credits

Created as a small demo skeleton to connect a static frontend to a Java Spring Boot backend.
