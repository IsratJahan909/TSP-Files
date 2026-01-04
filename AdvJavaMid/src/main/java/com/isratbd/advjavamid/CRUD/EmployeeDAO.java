package com.isratbd.advjavamid.CRUD;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;

public class EmployeeDAO {

    // CREATE
    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO emp (name, age, dob, salary, address) VALUES (?, ?, ?, ?, ?)";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, emp.getName());
        stmt.setInt(2, emp.getAge());

        if (emp.getDob() != null) {
            stmt.setDate(3, java.sql.Date.valueOf(emp.getDob()));
        } else {
            stmt.setNull(3, java.sql.Types.DATE);
        }

        stmt.setBigDecimal(4, emp.getSalary());
        stmt.setString(5, emp.getAddress());

        stmt.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }

    // READ
    public void getAllEmployees() {
        String sql = "SELECT * FROM employee";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Employee List:");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getLong("id") +
                        ", Name: " + rs.getString("name") +
                        ", Age: " + rs.getInt("age") +
                        ", DOB: " + rs.getDate("dob").toLocalDate() +
                        ", Salary: " + rs.getBigDecimal("salary") +
                        ", Address: " + rs.getString("address")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateEmployee(Long id, String newName, BigDecimal newSalary) {
        String sql = "UPDATE employee SET name = ?, salary = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newName);
            stmt.setBigDecimal(2, newSalary);
            stmt.setLong(3, id);

            stmt.executeUpdate();
            System.out.println("Employee Updated with ID: " + id);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteEmployee(Long id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
            System.out.println("Employee Deleted with ID: " + id);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

