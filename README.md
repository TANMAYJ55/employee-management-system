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
