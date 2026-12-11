package com.ems;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.util.DataAccessException;
import com.ems.util.Validator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addEmployee();
                    case "2" -> viewAll();
                    case "3" -> viewById();
                    case "4" -> updateEmployee();
                    case "5" -> deleteEmployee();
                    case "6" -> searchByName();
                    case "7" -> searchByDepartment();
                    case "0" -> { System.out.println("Goodbye!"); return; }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (DataAccessException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Employee Management System =====");
        System.out.println("1. Add employee");
        System.out.println("2. View all employees");
        System.out.println("3. View employee by ID");
        System.out.println("4. Update employee");
        System.out.println("5. Delete employee");
        System.out.println("6. Search by name");
        System.out.println("7. Search by department");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addEmployee() {
        Employee e = new Employee();
        e.setName(readName("Name: "));
        e.setEmail(readEmail("Email: "));
        e.setDepartment(readNonBlank("Department: "));
        e.setSalary(readSalary("Salary: "));
        e.setJoinDate(readDate("Join date (yyyy-MM-dd): "));
        if (service.addEmployee(e)) System.out.println("Employee added with ID " + e.getId());
    }

    private static void viewAll() {
        printList(service.getAllEmployees());
    }

    private static void viewById() {
        int id = readInt("Employee ID: ");
        Employee e = service.getEmployee(id);
        if (e == null) System.out.println("No employee found with ID " + id);
        else { printHeader(); System.out.println(e); }
    }

    private static void updateEmployee() {
        int id = readInt("Employee ID to update: ");
        Employee e = service.getEmployee(id);
        if (e == null) { System.out.println("No employee found with ID " + id); return; }
        System.out.println("Leave a field blank to keep the current value.");

        String name = readOptional("Name [" + e.getName() + "]: ");
        if (!name.isEmpty()) {
            if (Validator.isValidName(name)) e.setName(name.trim());
            else { System.out.println("Invalid name, keeping old value."); }
        }
        String email = readOptional("Email [" + e.getEmail() + "]: ");
        if (!email.isEmpty()) {
            if (Validator.isValidEmail(email)) e.setEmail(email.trim());
            else System.out.println("Invalid email, keeping old value.");
        }
        String dept = readOptional("Department [" + e.getDepartment() + "]: ");
        if (!dept.isEmpty()) e.setDepartment(dept.trim());

        String sal = readOptional("Salary [" + e.getSalary() + "]: ");
        if (!sal.isEmpty()) {
            BigDecimal s = Validator.parseSalary(sal);
            if (s != null) e.setSalary(s); else System.out.println("Invalid salary, keeping old value.");
        }
        String date = readOptional("Join date [" + e.getJoinDate() + "]: ");
        if (!date.isEmpty()) {
            LocalDate d = Validator.parseDate(date);
            if (d != null) e.setJoinDate(d); else System.out.println("Invalid date, keeping old value.");
        }
        System.out.println(service.updateEmployee(e) ? "Employee updated." : "Update failed.");
    }

    private static void deleteEmployee() {
        int id = readInt("Employee ID to delete: ");
        System.out.print("Are you sure? (y/n): ");
        if (!sc.nextLine().trim().equalsIgnoreCase("y")) { System.out.println("Cancelled."); return; }
        System.out.println(service.deleteEmployee(id) ? "Employee deleted." : "No employee found with ID " + id);
    }

    private static void searchByName() {
        printList(service.searchByName(readNonBlank("Name keyword: ")));
    }

    private static void searchByDepartment() {
        printList(service.searchByDepartment(readNonBlank("Department keyword: ")));
    }

    // ---------- output helpers ----------
    private static void printHeader() {
        System.out.println(String.format("%-5s %-22s %-28s %-15s %-12s %s",
                "ID", "NAME", "EMAIL", "DEPARTMENT", "SALARY", "JOINED"));
        System.out.println("-".repeat(100));
    }

    private static void printList(List<Employee> list) {
        if (list.isEmpty()) { System.out.println("No records found."); return; }
        printHeader();
        list.forEach(System.out::println);
    }

    // ---------- input helpers with validation ----------
    private static String readOptional(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            if (Validator.isNotBlank(s)) return s.trim();
            System.out.println("Value cannot be empty.");
        }
    }

    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            if (Validator.isValidName(s)) return s.trim();
            System.out.println("Enter a valid name (letters, spaces, . ' - only; 2-100 chars).");
        }
    }

    private static String readEmail(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            if (Validator.isValidEmail(s)) return s.trim();
            System.out.println("Enter a valid email address.");
        }
    }

    private static BigDecimal readSalary(String prompt) {
        while (true) {
            System.out.print(prompt);
            BigDecimal v = Validator.parseSalary(sc.nextLine());
            if (v != null) return v;
            System.out.println("Enter a valid non-negative number.");
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            LocalDate d = Validator.parseDate(sc.nextLine());
            if (d != null) return d;
            System.out.println("Use the format yyyy-MM-dd (e.g. 2024-03-25).");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            Integer v = Validator.parseInt(sc.nextLine());
            if (v != null) return v;
            System.out.println("Enter a valid integer.");
        }
    }
}
