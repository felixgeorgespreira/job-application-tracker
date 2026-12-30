# Job Application Tracker

A Spring Boot backend API for tracking internship and job applications.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit
- Mockito
- Postman

## Features

- Create a job application
- View all job applications
- View one application by ID
- Update an application
- Delete an application
- Search applications by company name or job title
- Filter applications by status
- Paginate and sort applications
- Validate required fields
- Store data in PostgreSQL

## Application Statuses

- SAVED
- APPLIED
- INTERVIEWING
- OFFER
- REJECTED

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/applications` | Get all applications with pagination |
| POST | `/api/applications` | Create a new application |
| GET | `/api/applications/{id}` | Get one application by ID |
| PUT | `/api/applications/{id}` | Update an application |
| DELETE | `/api/applications/{id}` | Delete an application |
| GET | `/api/applications/status/{status}` | Filter applications by status |
| GET | `/api/applications/search?keyword=software` | Search by company or job title |

## Example Request

```json
{
  "companyName": "Amazon",
  "jobTitle": "Software Development Engineer Intern",
  "location": "Seattle, WA",
  "jobUrl": "https://www.amazon.jobs",
  "status": "APPLIED",
  "dateApplied": "2026-07-15",
  "deadline": "2026-08-20",
  "notes": "Applied after tailoring resume."
}
```

## Local Setup

Create a PostgreSQL database named:

```text
job_application_tracker
```

Set the database password using an environment variable:

```text
DB_PASSWORD=your_postgres_password
```

The application uses this property:

```properties
spring.datasource.password=${DB_PASSWORD}
```

## Running the Application

Run the Spring Boot application from IntelliJ using the main class:

```text
JobApplicationTrackerApplication
```

The backend runs on:

```text
http://localhost:8080
```

## Running Tests

Run all tests with:

```bash
./mvnw test
```

On Windows:

```bash
mvnw.cmd test
```

The project includes service and controller unit tests using JUnit and Mockito.