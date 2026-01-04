package com.abc.crud.EmployeesProject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    // CREATE
    public void addEmployee(Employee em) {
        String sql = "INSERT INTO employees (name, age, dob, salary, address) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = EmployeeConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, em.getName());
            ps.setInt(2, em.getAge());
            ps.setDate(3, Date.valueOf(em.getDob()));
            ps.setBigDecimal(4, em.getSalary());
            ps.setString(5, em.getAddress());
            ps.executeUpdate();
            System.out.println("✅ Employee added successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Failed to add employee: " + e.getMessage());
        }
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        List<Employee> emList = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection con = EmployeeConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getBigDecimal("salary"),
                        rs.getString("address")
                );
                emList.add(emp);
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to fetch employees: " + e.getMessage());
        }

        return emList;
    }

    // READ BY ID
    public Employee getById(int id) {
        Employee em = null;
        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection con = EmployeeConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    em = new Employee(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getDate("dob").toLocalDate(),
                            rs.getBigDecimal("salary"),
                            rs.getString("address")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to fetch employee by ID: " + e.getMessage());
        }

        return em;
    }

    // UPDATE
    public void updateEmployee(Employee em) {
        String sql = "UPDATE employees SET name = ?, age = ?, dob = ?, salary = ?, address = ? WHERE id = ?";

        try (Connection con = EmployeeConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, em.getName());
            ps.setInt(2, em.getAge());
            ps.setDate(3, Date.valueOf(em.getDob()));
            ps.setBigDecimal(4, em.getSalary());
            ps.setString(5, em.getAddress());
            ps.setLong(6, em.getId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Employee updated successfully!");
            } else {
                System.out.println("⚠️ Employee not found with ID: " + em.getId());
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to update employee: " + e.getMessage());
        }
    }

    // DELETE
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection con = EmployeeConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Employee deleted successfully!");
            } else {
                System.out.println("⚠️ No employee found with ID: " + id);
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to delete employee: " + e.getMessage());
        }
    }
}
