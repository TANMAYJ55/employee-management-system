package com.ems.service;

import com.ems.dao.EmployeeDAO;
import com.ems.dao.EmployeeDAOImpl;
import com.ems.model.Employee;

import java.util.List;

/** Business layer between the console UI and the DAO. */
public class EmployeeService {
    private final EmployeeDAO dao = new EmployeeDAOImpl();

    public boolean addEmployee(Employee e)      { return dao.add(e); }
    public boolean updateEmployee(Employee e)   { return dao.update(e); }
    public boolean deleteEmployee(int id)       { return dao.delete(id); }
    public Employee getEmployee(int id)         { return dao.findById(id); }
    public List<Employee> getAllEmployees()     { return dao.findAll(); }
    public List<Employee> searchByName(String k)       { return dao.searchByName(k.trim()); }
    public List<Employee> searchByDepartment(String d) { return dao.searchByDepartment(d.trim()); }
}
