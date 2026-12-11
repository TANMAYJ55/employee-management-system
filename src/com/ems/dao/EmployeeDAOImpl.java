package com.ems.dao;

import com.ems.model.Employee;
import com.ems.util.DBConnection;
import com.ems.util.DataAccessException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    private static final String INSERT =
            "INSERT INTO employees (name, email, department, salary, join_date) VALUES (?, ?, ?, ?, ?)";
    private static final String UPDATE =
            "UPDATE employees SET name=?, email=?, department=?, salary=?, join_date=? WHERE id=?";
    private static final String DELETE = "DELETE FROM employees WHERE id=?";
    private static final String SELECT_BY_ID = "SELECT * FROM employees WHERE id=?";
    private static final String SELECT_ALL = "SELECT * FROM employees ORDER BY id";
    private static final String SEARCH_NAME = "SELECT * FROM employees WHERE name LIKE ? ORDER BY name";
    private static final String SEARCH_DEPT = "SELECT * FROM employees WHERE department LIKE ? ORDER BY name";

    @Override
    public boolean add(Employee e) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setBigDecimal(4, e.getSalary());
            ps.setDate(5, Date.valueOf(e.getJoinDate()));
            int rows = ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) e.setId(keys.getInt(1));
            }
            return rows > 0;
        } catch (SQLException ex) {
            throw new DataAccessException(friendly(ex, "add employee"), ex);
        }
    }

    @Override
    public boolean update(Employee e) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(UPDATE)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setBigDecimal(4, e.getSalary());
            ps.setDate(5, Date.valueOf(e.getJoinDate()));
            ps.setInt(6, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DataAccessException(friendly(ex, "update employee"), ex);
        }
    }

    @Override
    public boolean delete(int id) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(DELETE)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DataAccessException(friendly(ex, "delete employee"), ex);
        }
    }

    @Override
    public Employee findById(int id) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        } catch (SQLException ex) {
            throw new DataAccessException(friendly(ex, "find employee"), ex);
        }
    }

    @Override
    public List<Employee> findAll() {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            return mapAll(rs);
        } catch (SQLException ex) {
            throw new DataAccessException(friendly(ex, "list employees"), ex);
        }
    }

    @Override
    public List<Employee> searchByName(String keyword) {
        return search(SEARCH_NAME, keyword);
    }

    @Override
    public List<Employee> searchByDepartment(String department) {
        return search(SEARCH_DEPT, department);
    }

    private List<Employee> search(String sql, String keyword) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                return mapAll(rs);
            }
        } catch (SQLException ex) {
            throw new DataAccessException(friendly(ex, "search employees"), ex);
        }
    }

    private List<Employee> mapAll(ResultSet rs) throws SQLException {
        List<Employee> list = new ArrayList<>();
        while (rs.next()) list.add(map(rs));
        return list;
    }

    private Employee map(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("department"),
                rs.getBigDecimal("salary"),
                rs.getDate("join_date").toLocalDate());
    }

    private String friendly(SQLException ex, String action) {
        if (ex.getErrorCode() == 1062) return "Email already exists.";
        return "Database error while trying to " + action + ": " + ex.getMessage();
    }
}
