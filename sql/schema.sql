CREATE DATABASE IF NOT EXISTS ems_db;
USE ems_db;

CREATE TABLE IF NOT EXISTS employees (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(100)  NOT NULL,
    email      VARCHAR(100)  NOT NULL UNIQUE,
    department VARCHAR(50)   NOT NULL,
    salary     DECIMAL(10,2) NOT NULL CHECK (salary >= 0),
    join_date  DATE          NOT NULL
);

INSERT INTO employees (name, email, department, salary, join_date) VALUES
('Rahul Patil', 'rahul@example.com', 'Engineering', 65000, '2023-06-15'),
('Sneha Jadhav', 'sneha@example.com', 'HR', 48000, '2022-11-01');
