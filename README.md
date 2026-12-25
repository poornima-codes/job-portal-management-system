# Job Portal Management System

A full-stack job portal built with Java, Spring Boot, React, and MySQL. It supports candidate registration/login, recruiter job publishing, job search, applications, and role-aware workflows.

## Stack
- Backend: Java 17, Spring Boot 3, Spring Data JPA, Spring Security, JWT
- Frontend: React 18, Vite
- Database: MySQL 8
- Local environment: Docker Compose

## Run locally
1. Install Docker Desktop.
2. Copy `.env.example` to `.env` and update the secrets.
3. Run `docker compose up --build`.
4. API: http://localhost:8080 | UI: http://localhost:5173

For local development without Docker:
- Backend: `cd backend && ./mvnw spring-boot:run` (or `mvn spring-boot:run`)
- Frontend: `cd frontend && npm install && npm run dev`

## Main API
- `POST /api/auth/register` — create candidate/recruiter account
- `POST /api/auth/login` — authenticate and receive JWT
- `GET /api/jobs` — browse/search jobs
- `POST /api/jobs` — recruiter creates a job (JWT required)
- `POST /api/jobs/{id}/apply` — candidate applies (JWT required)
- `GET /api/applications/mine` — list current user's applications

## Notes
This repository is an application project intended for local development and extension. Before production deployment, configure HTTPS, managed secrets, email verification, rate limiting, file storage, migrations, and comprehensive automated tests. Never commit real credentials.
