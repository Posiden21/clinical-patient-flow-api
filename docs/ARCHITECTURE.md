# System Architecture

## Purpose

Clinical Patient Flow API models a small, synthetic patient-flow backend. It supports patient registration, encounter creation, encounter status updates, and department queue lookup.

This project uses synthetic data only. No data is derived from actual Penn patients or any real patient population.

## High-Level Architecture

```mermaid
flowchart LR
    Client["Client: Postman, Swagger UI, HTTP Client"] --> Controller["Spring MVC Controllers"]
    Controller --> Service["Service Layer"]
    Service --> Repository["Spring Data JPA Repositories"]
    Repository --> Database["PostgreSQL"]
    Service --> DTOs["DTO Mapping"]
    Controller --> Exceptions["Global Exception Handler"]
```

## Layers

### Controller Layer

Controllers define the REST API contract and validate incoming request bodies.

- `PatientController`
- `EncounterController`
- `DepartmentController`
- `HealthController`

### DTO Layer

DTOs separate external API payloads from internal database entities.

- `CreatePatientRequest`
- `PatientResponse`
- `CreateEncounterRequest`
- `EncounterResponse`
- `UpdateEncounterStatusRequest`
- `DepartmentQueueResponse`

### Service Layer

Services contain workflow logic.

- `PatientService` creates and reads patients.
- `EncounterService` creates encounters and updates encounter status.
- `DepartmentService` builds active department queues.
- `EncounterMapper` maps entities into response DTOs.

### Persistence Layer

Spring Data JPA repositories handle database access.

- `PatientRepository`
- `EncounterRepository`
- `DepartmentRepository`

### Database

PostgreSQL stores:

- `patients`
- `departments`
- `encounters`

The application uses Hibernate `ddl-auto=update` for local development. Production systems should use migrations with Flyway or Liquibase.

## Domain Model

```mermaid
erDiagram
    PATIENT ||--o{ ENCOUNTER : has
    DEPARTMENT ||--o{ ENCOUNTER : receives

    PATIENT {
        long id
        string firstName
        string lastName
        int age
        string medicalRecordNumber
        instant createdAt
    }

    DEPARTMENT {
        long id
        string name
        string location
    }

    ENCOUNTER {
        long id
        long patientId
        long departmentId
        string status
        string chiefComplaint
        instant arrivedAt
    }
```

## Queue Rules

`GET /departments/{id}/queue` returns encounters in arrival order when their status is:

- `WAITING`
- `IN_TRIAGE`
- `IN_TREATMENT`

Completed or inactive encounters are excluded:

- `DISCHARGED`
- `CANCELLED`

## Error Handling

The API returns consistent JSON errors through `GlobalExceptionHandler`.

Example:

```json
{
  "timestamp": "2026-08-14T19:00:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "Patient not found",
  "path": "/patients/999"
}
```

## Deployment Architecture

```mermaid
flowchart LR
    GitHub["GitHub Repository"] --> Actions["GitHub Actions CI"]
    Actions --> Tests["JUnit Test + Maven Build"]
    Actions --> Azure["Azure Web App"]
    Azure --> Postgres["Azure Database for PostgreSQL"]
```

## Security And Data Note

This is a learning project and should not store protected health information. Use only synthetic records such as `SYN-000001`.
