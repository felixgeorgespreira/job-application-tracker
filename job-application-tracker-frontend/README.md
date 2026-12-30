# Job Application Tracker Frontend

React frontend for the Job Application Tracker full-stack project.

This app connects to a Spring Boot backend API and lets users manage internship and job applications from the browser.

## Tech Stack

- React
- Vite
- JavaScript
- CSS
- Spring Boot API

## Features

- View job applications from the backend
- Create a new application
- Edit an existing application
- Delete an application
- Search applications by keyword
- Filter applications by status
- See summary counts by status
- Show loading and error messages
- Sort applications newest first

## Backend Requirement

The Spring Boot backend should be running on:

```text
http://localhost:8080
```

The frontend calls these API endpoints:

```text
GET    /api/applications
POST   /api/applications
PUT    /api/applications/{id}
DELETE /api/applications/{id}
GET    /api/applications/search?keyword=...
GET    /api/applications/status/{status}
```

## Run The Frontend

Install dependencies:

```powershell
npm.cmd install
```

Start the development server:

```powershell
npm.cmd run dev
```

Open the app in the browser:

```text
http://localhost:5173
```

## Build The Frontend

Create a production build:

```powershell
npm.cmd run build
```

Preview the production build:

```powershell
npm.cmd run preview
```

## Project Structure

```text
src/
  components/
    ApplicationCard.jsx
    ApplicationForm.jsx
  App.jsx
  App.css
  main.jsx
```

## Learning Notes

Important React concepts used in this project:

- Components
- Props
- State with `useState`
- Side effects with `useEffect`
- Controlled forms
- Event handlers
- API calls with `fetch`
- Conditional rendering
- Lists with `.map()`
