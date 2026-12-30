# Job Application Tracker

A full-stack application for organizing internship and job applications, built with **Java 17, Spring Boot, PostgreSQL, and React**.

Built by **Felix Georges Preira** to keep application details, deadlines, notes, and progress together while demonstrating a layered REST backend and a connected React interface.

## Features

- Create, view, edit, and delete applications.
- Track Saved, Applied, Interviewing, Offer, and Rejected statuses.
- Search company names and job titles; filter applications by status.
- Record location, job URL, date applied, deadline, and notes.
- Display status counts for the currently loaded results.
- Persist records in PostgreSQL with automatic creation and update timestamps.
- Validate required fields and return field-level validation errors.
- Retrieve paginated and sortable results through the REST API.

## Technology and architecture

| Layer | Tools |
| --- | --- |
| Backend | Java 17, Spring Boot, Spring MVC, Spring Data JPA, Hibernate, Jakarta Validation |
| Database | PostgreSQL |
| Frontend | React, JavaScript, Vite, CSS |
| Tests | JUnit, Mockito, Spring MVC tests |
| Build | Maven Wrapper, npm |

The React client calls the REST controller. Services handle application operations, and a JPA repository persists entities in PostgreSQL. A global exception handler formats validation errors.

- `job-application-tracker/` - Spring Boot backend and tests.
- `job-application-tracker-frontend/` - React frontend.

## Run locally

### Prerequisites

JDK 17 or newer with `JAVA_HOME` configured, a compatible recent Node.js LTS release with npm, and PostgreSQL.

### 1. Create the database

Run in pgAdmin or psql:

```sql
CREATE DATABASE job_application_tracker;
```

The development configuration connects to `localhost:5432` as `postgres`. Override connection settings with `SPRING_DATASOURCE_URL` and `SPRING_DATASOURCE_USERNAME` if needed. Hibernate creates or updates the application table on startup.

### 2. Start the backend

From the repository root, in PowerShell:

```powershell
cd job-application-tracker
$env:DB_PASSWORD = "your-local-postgres-password"
.\mvnw.cmd spring-boot:run
```

On macOS/Linux, export `DB_PASSWORD` and run `sh mvnw spring-boot:run`.

The API runs at `http://localhost:8080/api/applications`.

### 3. Start the frontend

In a second terminal, from the repository root:

```powershell
cd job-application-tracker-frontend
npm.cmd ci
npm.cmd run dev -- --port 5173 --strictPort
```

On macOS/Linux use `npm` instead of `npm.cmd`. Open `http://localhost:5173`. The frontend API URL and backend CORS configuration currently target these local ports.

## REST API

| Method | Endpoint | Purpose |
| --- | --- | --- |
| GET | `/api/applications?page=0&size=5&sortBy=id` | List a page of applications |
| GET | `/api/applications/{id}` | Retrieve an application |
| POST | `/api/applications` | Create an application |
| PUT | `/api/applications/{id}` | Update an application |
| DELETE | `/api/applications/{id}` | Delete an application |
| GET | `/api/applications/search?keyword=example` | Search company names and job titles |
| GET | `/api/applications/status/APPLIED` | Filter by status |

Example POST body:

```json
{
  "companyName": "Example Company",
  "jobTitle": "Backend Engineering Intern",
  "location": "Atlanta, GA",
  "jobUrl": "https://example.com/careers",
  "status": "APPLIED",
  "dateApplied": "2026-12-30",
  "deadline": "2027-01-31",
  "notes": "Java, Spring Boot, and SQL role."
}
```

Company name and job title must be nonblank, and status is required. List responses use Spring's page structure; search and status endpoints return arrays. Missing records return HTTP 404 for lookup, update, and deletion.

## Verification

Backend:

```powershell
cd job-application-tracker
.\mvnw.cmd test
```

Frontend:

```powershell
cd job-application-tracker-frontend
npm.cmd ci
npm.cmd run lint
npm.cmd run build
```

The test suite includes controller and service tests. The database-backed context smoke test is currently disabled because it requires local PostgreSQL configuration.

## Current scope

This is a local development portfolio project. Authentication and user-specific data isolation are not implemented; run the API in a trusted local environment. The frontend currently loads the API's default first page of five records, and summary counts reflect the loaded results. Search matches company names and job titles. Production deployment, authentication, and frontend pagination are potential next steps.

Database credentials, personal application records, IDE settings, dependencies, and build output are excluded from the publishing copy. Configure credentials through environment variables; never commit real passwords or tokens.

