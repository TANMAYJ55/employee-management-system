# Employee Management System

Console-based Java application for managing employee records with full CRUD and search, backed by MySQL via JDBC (no build tool required).

## Features
- Add, view, update, delete employees
- Search by name or department
- `PreparedStatement` everywhere (prevents SQL injection)
- Input validation (name, email, salary, date) and exception handling
- Layered design: `model` -> `dao` -> `service` -> console UI (`Main`)

## Tech Stack
Java 17+, JDBC, MySQL 8

## Setup
1. Install JDK 17+ and MySQL.
2. Download the MySQL Connector/J jar (Platform Independent) and put it in `lib/`.
3. Create the DB: `mysql -u root -p < sql/schema.sql`
4. Copy `db.properties.example` to `db.properties` and set your MySQL password.
5. Compile and run:
   - Windows: `compile.bat` then `run.bat`
   - Linux/Mac: `./compile.sh` then `./run.sh`

## Structure
```
sql/schema.sql
src/com/ems/Main.java
src/com/ems/model/Employee.java
src/com/ems/dao/EmployeeDAO.java, EmployeeDAOImpl.java
src/com/ems/service/EmployeeService.java
src/com/ems/util/DBConnection.java, Validator.java, DataAccessException.java
lib/   (MySQL connector jar)
```
## Screenshots

<img width="1422" height="339" alt="Screenshot 2026-12-11 224626" src="https://github.com/user-attachments/assets/5d921049-d542-4e9d-bf53-14ebde232996" />

<img width="1426" height="346" alt="Screenshot 2026-12-11 224655" src="https://github.com/user-attachments/assets/9e336c52-2162-4ed5-89e1-41de30469e0e" />

<img width="1395" height="204" alt="Screenshot 2026-12-11 224716" src="https://github.com/user-attachments/assets/49b06c1a-d794-45e7-ba8c-ce83aeeaeae4" />




