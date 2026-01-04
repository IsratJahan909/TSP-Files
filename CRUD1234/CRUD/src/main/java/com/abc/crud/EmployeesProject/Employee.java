
package com.abc.crud.EmployeesProject;

import java.math.BigDecimal;
import java.time.LocalDate;


public class Employee {
    private Long id;
    private String name;
    private Integer age;
    private LocalDate dob;
    private BigDecimal salary;
    private String address;
    
    public Employee(){}

    public Employee(Long id, String name, Integer age, LocalDate dob, BigDecimal salary, String address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dob = dob;
        this.salary = salary;
        this.address = address;
    }

    public Employee(String name, Integer age, LocalDate dob, BigDecimal salary, String address) {
        this.name = name;
        this.age = age;
        this.dob = dob;
        this.salary = salary;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee{" + "ID=" + id + ", Name=" + name + ", Age=" + age + ", DOB=" + dob + ", Salary=" + salary + ", Address=" + address + '}';
    }
    
    
    
}
