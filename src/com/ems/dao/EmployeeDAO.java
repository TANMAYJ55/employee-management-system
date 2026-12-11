package com.ems.dao;

import com.ems.model.Employee;
import java.util.List;

public interface EmployeeDAO {
    boolean add(Employee e);
    boolean update(Employee e);
    boolean delete(int id);
    Employee findById(int id);
    List<Employee> findAll();
    List<Employee> searchByName(String keyword);
    List<Employee> searchByDepartment(String department);
}
