
package com.isratbd.curdproject.Entity.DatabaseConnection.EmployeeDAO.Main;

import com.isratbd.curdproject.Entity.DatabaseConnection.EmployeeDAO.EmployeeDAO;
import com.isratbd.curdproject.Entity.Employee;
import java.math.BigDecimal;
import java.time.LocalDate;




public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();

//        // CREATE
//        Employee e1 = new Employee(1L, "Rahim", 25, LocalDate.of(1999, 5, 12), new BigDecimal("25000"), "Dhaka");
//        dao.addEmployee(e1);
//
//        Employee e2 = new Employee(2L, "Karim", 30, LocalDate.of(1994, 1, 20), new BigDecimal("35000"), "Chattogram");
//        dao.addEmployee(e2);

//        // READ ALL
//        System.out.println("\nAll Employees:");
//        dao.getAllEmployees().forEach(System.out::println);
////
//        // READ by ID
//        System.out.println("\nGet Employee by ID 1:");
//        System.out.println(dao.getEmployeeById(1L));
//
//        // UPDATE
//        Employee updated = new Employee(1L, "Rahim Uddin", 26, LocalDate.of(1999, 5, 12), new BigDecimal("28000"), "Dhaka, Bangladesh");
//        dao.updateEmployee(updated);
//
//        // DELETE
//        dao.deleteEmployee(2L);
//
        // Final List
        System.out.println("\nFinal Employees:");
        dao.getAllEmployees().forEach(System.out::println);
    }
}


