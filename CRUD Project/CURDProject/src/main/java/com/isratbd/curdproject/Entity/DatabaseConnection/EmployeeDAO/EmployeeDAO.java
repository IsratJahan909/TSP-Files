
package com.isratbd.curdproject.Entity.DatabaseConnection.EmployeeDAO;

import com.isratbd.curdproject.Entity.DatabaseConnection.DatabaseConnection;
import com.isratbd.curdproject.Entity.Employee;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;




public class EmployeeDAO {

    // CREATE
    public void addEmployee(Employee employee) {
        String sql = "INSERT INTO employee (id, name, age, dob, salary, address) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, employee.getId());
            ps.setString(2, employee.getName());
            ps.setInt(3, employee.getAge());
            ps.setDate(4, Date.valueOf(employee.getDateOfBirth()));
            ps.setBigDecimal(5, employee.getSalary());
            ps.setString(6, employee.getAddress());

            ps.executeUpdate();
            System.out.println("Employee added: " + employee.getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Employee e = new Employee(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getBigDecimal("salary"),
                        rs.getString("address")
                );
                employees.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employees;
    }

    // READ by ID
    public Employee getEmployeeById(Long id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getBigDecimal("salary"),
                        rs.getString("address")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE
    public void updateEmployee(Employee employee) {
        String sql = "UPDATE employee SET name=?, age=?, dob=?, salary=?, address=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, employee.getName());
            ps.setInt(2, employee.getAge());
            ps.setDate(3, Date.valueOf(employee.getDateOfBirth()));
            ps.setBigDecimal(4, employee.getSalary());
            ps.setString(5, employee.getAddress());
            ps.setLong(6, employee.getId());

            ps.executeUpdate();
            System.out.println("Employee updated: " + employee.getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteEmployee(Long id) {
        String sql = "DELETE FROM employee WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
            System.out.println("Employee deleted with ID: " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


