package com.isratbd.advjavamid.CRUD;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        EmployeeDAO crud = new EmployeeDAO();

        // Create Employees
        Employee e1 = new Employee(1L, "Rakib", 25, LocalDate.of(2000, 5, 10), new BigDecimal("35000"), "Dhaka");
        Employee e2 = new Employee(2L, "Anika", 28, LocalDate.of(1997, 3, 15), new BigDecimal("40000"), "Chittagong");
        Employee e3 = new Employee(3L, "Jamal", 30, LocalDate.of(1995, 1, 20), new BigDecimal("45000"), "Khulna");
        Employee e4 = new Employee(4L, "Jamal", 35, LocalDate.of(1995, 2, 20), new BigDecimal("4500"), "Barishal");

        crud.addEmployee(e1);
        crud.addEmployee(e2);
        crud.addEmployee(e3);
         crud.addEmployee(e4);

        // Read All Employees
        crud.getAllEmployees();

        // Update Employee
        crud.updateEmployee(4L, "Anika Jahan", new BigDecimal("4200"));

        // Read Again
        crud.getAllEmployees();

        // Delete Employee
        crud.deleteEmployee(3L);

        // Final List
        crud.getAllEmployees();
    }
}
