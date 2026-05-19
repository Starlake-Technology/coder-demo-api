# Legal Cases Demo API

A demo REST API built with Spring Boot, Kotlin, and PostgreSQL, modelling a simple legal case management domain. Intended as a development demonstrator.

## Prerequisites

- Java 21+
- Maven 3.9+
- PostgreSQL 15+

## Configuration

Connection details are read from a `.env` file in the project root (already present with defaults). Edit it to match your local Postgres instance:

```
DB_HOST=localhost
DB_PORT=5432
DB_NAME=legalcases
DB_USER=postgres
DB_PASSWORD=postgres
SERVER_PORT=8080
```

Spring Boot imports this file automatically via `spring.config.import`. No extra tooling required.

### Create the database

```sql
CREATE DATABASE legalcases;
```

Flyway will create and seed all tables on first startup.

## Running

```bash
cd demo-api
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`.

## Building a runnable JAR

```bash
mvn clean package
java -jar target/legal-cases-api-0.0.1-SNAPSHOT.jar
```

## Debugging

### IntelliJ IDEA

1. Open the `demo-api` folder as a Maven project.
2. Let IntelliJ import dependencies.
3. Open `DemoApiApplication.kt`.
4. Click the gutter icon next to `fun main(...)` and select **Debug**.
5. Set breakpoints anywhere — the debugger will pause execution there.

> The `.env` file in the project root is picked up automatically when running via IntelliJ's run/debug configuration, as the working directory defaults to the project root.

### VS Code

1. Install the **Kotlin** and **Spring Boot Dashboard** extensions.
2. Open the `demo-api` folder.
3. Add a launch configuration in `.vscode/launch.json`:

```json
{
  "type": "kotlin",
  "request": "launch",
  "name": "Debug Legal Cases API",
  "mainClass": "com.demo.legalcases.DemoApiApplicationKt",
  "projectRoot": "${workspaceFolder}"
}
```

4. Press **F5** to start with the debugger attached.

### Remote debug (JAR)

```bash
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005 \
     -jar target/legal-cases-api-0.0.1-SNAPSHOT.jar
```

Then attach your IDE's remote debugger to `localhost:5005`.

## API Reference

### Clients

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/clients` | List all clients. Optional `?lastName=` filter. |
| GET | `/api/clients/{id}` | Get a client by ID. |
| POST | `/api/clients` | Create a new client. |

**Create client — example request:**
```bash
curl -X POST http://localhost:8080/api/clients \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Alice","lastName":"Novak","email":"alice.novak@example.com","phone":"555-0200"}'
```

### Cases

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/cases` | List all cases. Optional `?status=` or `?caseType=` filter. |
| GET | `/api/cases/{id}` | Get a case by ID. |
| POST | `/api/cases` | Create a new case. |
| PATCH | `/api/cases/{id}/status` | Update case status. |

**Valid `status` values:** `OPEN`, `IN_PROGRESS`, `CLOSED`, `DISMISSED`

**Valid `caseType` values:** `CRIMINAL`, `CIVIL`, `FAMILY`, `CORPORATE`, `EMPLOYMENT`

**Create case — example request:**
```bash
curl -X POST http://localhost:8080/api/cases \
  -H 'Content-Type: application/json' \
  -d '{"caseNumber":"CASE-2025-001","title":"Novak v. City Council","caseType":"CIVIL","clientId":1}'
```

**Update case status — example:**
```bash
curl -X PATCH 'http://localhost:8080/api/cases/1/status?status=IN_PROGRESS'
```

## Database Migrations

Flyway migrations live in `src/main/resources/db/migration/`. `V1__init.sql` creates the schema and inserts three seed clients and cases so the API returns data immediately on first run.

## Project Structure

```
demo-api/
├── .env                          # Local connection config (do not commit credentials)
├── pom.xml
└── src/main/
    ├── kotlin/com/demo/legalcases/
    │   ├── DemoApiApplication.kt
    │   ├── controller/           # REST controllers
    │   ├── domain/               # JPA entities + enums
    │   ├── dto/                  # Request / response data classes
    │   ├── repository/           # Spring Data JPA interfaces
    │   └── service/              # Business logic
    └── resources/
        ├── application.yml
        └── db/migration/         # Flyway SQL scripts
```
