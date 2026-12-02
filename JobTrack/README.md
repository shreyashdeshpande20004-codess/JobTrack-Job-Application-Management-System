# JobTrack – Job Application Management System

JobTrack is a learning/portfolio project built with Java 21, Spring Boot, Spring Data JPA, Hibernate, MySQL, and a small HTML/CSS/JavaScript frontend.

## Features
- Add, view, edit, and delete job applications.
- Track APPLIED, SHORTLISTED, INTERVIEW, SELECTED, REJECTED, and WITHDRAWN statuses.
- Search by company or job title.
- Filter by application status.
- Dashboard counts by status.
- Bean Validation for required fields, email format, and non-negative salary.
- Centralized handling for validation errors and missing records.

## Requirements
- JDK 21 (JDK 17+ may work with this Spring Boot version; this project is configured for 21)
- MySQL 8.x or compatible MySQL server
- Maven 3.6+ (or use the included Maven wrapper if available in your generated environment)
- VS Code with Extension Pack for Java and Spring Boot Extension Pack

## 1. Create the database
Start your MySQL server, then run:
```sql
CREATE DATABASE jobtrack_db;
```
The application JDBC URL also includes `createDatabaseIfNotExist=true`, but creating it manually is recommended for learning.

## 2. Configure database credentials
Default local settings are:
- URL: `jdbc:mysql://localhost:3306/jobtrack_db`
- Username: `root`
- Password: empty

If your MySQL password is not empty, set environment variables in Windows CMD before starting:
```cmd
set DB_USERNAME=root
set DB_PASSWORD=your_mysql_password
```
You can also override the JDBC URL:
```cmd
set DB_URL=jdbc:mysql://localhost:3306/jobtrack_db
```
Do not commit real credentials to GitHub. For a portfolio/production deployment, use environment variables or a secrets manager.

## 3. Run the project
Open a terminal in the folder containing `pom.xml`:
```cmd
mvn spring-boot:run
```
Or in VS Code, open `JobTrackApplication.java` and click Run.

When startup succeeds, open:
- Frontend: http://localhost:8080/
- API base: http://localhost:8080/api/jobs
- Dashboard: http://localhost:8080/api/jobs/dashboard

## 4. REST API reference

| Method | URL | Purpose |
|---|---|---|
| GET | `/api/jobs` | List all applications |
| GET | `/api/jobs?search=java` | Search company or job title |
| GET | `/api/jobs?status=INTERVIEW` | Filter by status |
| GET | `/api/jobs/{id}` | Fetch one application |
| POST | `/api/jobs` | Create an application |
| PUT | `/api/jobs/{id}` | Update an application |
| DELETE | `/api/jobs/{id}` | Delete an application |
| GET | `/api/jobs/dashboard` | Dashboard counts |

### Example POST request
Use Postman: POST `http://localhost:8080/api/jobs`
Header: `Content-Type: application/json`
Body (raw JSON):
```json
{
  "companyName": "Infosys",
  "jobTitle": "Java Developer",
  "location": "Pune",
  "jobType": "Full-time",
  "contactEmail": "careers@example.com",
  "salary": 450000,
  "status": "APPLIED",
  "appliedDate": "2026-11-17",
  "notes": "Applied through the company careers page"
}
```

### Example dashboard response
```json
{
  "total": 1,
  "applied": 1,
  "shortlisted": 0,
  "interview": 0,
  "selected": 0,
  "rejected": 0,
  "withdrawn": 0
}
```

## Project structure
```text
src/main/java/com/jobtrack/
  JobTrackApplication.java
  entity/
    ApplicationStatus.java
    JobApplication.java
  repository/
    JobApplicationRepository.java
  service/
    JobApplicationService.java
    ResourceNotFoundException.java
  controller/
    JobApplicationController.java
    ApiExceptionHandler.java
src/main/resources/
  application.properties
  static/index.html
```

## How the layers work
1. **Entity:** `JobApplication` maps Java fields to columns in the `job_applications` table. `ApplicationStatus` limits status values.
2. **Repository:** `JobApplicationRepository` extends `JpaRepository`, which provides CRUD operations and derived query methods.
3. **Service:** `JobApplicationService` contains application logic and calls the repository. Constructor injection supplies the repository.
4. **Controller:** `JobApplicationController` exposes HTTP endpoints and delegates work to the service.
5. **Exception handler:** `ApiExceptionHandler` returns useful HTTP error responses.
6. **Frontend:** `static/index.html` is served by Spring Boot and calls the REST API using `fetch()`.

## Important notes
- This is a single-user portfolio demo. It does not include user accounts, login, role-based access, or per-user data isolation.
- `spring.jpa.hibernate.ddl-auto=update` is convenient for local development. For production, use schema migrations such as Flyway or Liquibase and review schema changes.
- Do not use real personal data or commit database passwords to source control.
- Add automated tests, authentication, pagination, and deployment before presenting it as a production-ready system.
