# Task 2 — Database Integration & Migrations

Connects a Spring Boot app to PostgreSQL and manages the schema with
Flyway migrations, with a normalized two-table schema (`departments`
and `employees` linked by foreign key) plus seed data.

## Stack
Java 17 · Spring Boot 3 · Spring Data JPA · PostgreSQL · Flyway

## 1. Start PostgreSQL
```bash
docker run --name task2-postgres -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=task2_db -p 5432:5432 -d postgres:16
```
Or use a local install and `CREATE DATABASE task2_db;`. Update credentials
in `application.properties` if yours differ.

## 2. Run the app
```bash
mvn spring-boot:run
```
On startup Flyway runs, in order:
- `V1__create_schema.sql` — creates `departments` and `employees` tables (FK relationship)
- `V2__seed_data.sql` — inserts 3 departments and 4 employees

Screenshot the console output showing Flyway applying these migrations —
that's your strongest evidence for this task.

## 3. Schema design

```
departments                employees
------------                ---------
id (PK)                     id (PK)
name (unique)                name
                             email (unique)
                             salary
                             department_id (FK -> departments.id)
```

## 4. Sample queries (also exposed as REST endpoints below)

```sql
-- All employees in a department
SELECT e.* FROM employees e
JOIN departments d ON e.department_id = d.id
WHERE d.name = 'Engineering';

-- Average salary per department
SELECT d.name, AVG(e.salary)
FROM employees e JOIN departments d ON e.department_id = d.id
GROUP BY d.name;
```

## 5. Verify via the API
```bash
curl http://localhost:8080/api/data/departments
curl http://localhost:8080/api/data/employees
curl http://localhost:8080/api/data/employees/by-department/Engineering
curl http://localhost:8080/api/data/employees/avg-salary-by-department
```
Screenshot these responses too — they prove the migration + seed data
round-trips correctly through JPA.

## Submission checklist for Task 2
- [ ] Push this project (including `db/migration/*.sql`) to a public GitHub repo
- [ ] Screenshot Flyway migration output in the console
- [ ] Screenshot the 4 curl/API responses above
- [ ] Write a DOCX/PDF with: goal, schema diagram, migration files, config details, sample queries, GitHub link
- [ ] Submit the doc's public link under "Task 2" on the submission form
