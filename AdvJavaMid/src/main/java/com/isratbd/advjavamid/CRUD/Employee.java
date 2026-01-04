package com.isratbd.advjavamid.CRUD;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {
    private Long id;
    private String name;
    private Integer age;
    private LocalDate dob;
    private BigDecimal salary;
    private String address;

    public Employee(Long id) {
        this.id = id;
    }

    public Employee(String name) {
        this.name = name;
    }

    public Employee(Integer age) {
        this.age = age;
    }

    public Employee(Long id, String name, Integer age, LocalDate dateOfBirth, BigDecimal salary, String address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dob = dob;
        this.salary = salary;
        this.address = address;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public Employee(BigDecimal salary) {
        this.salary = salary;
    }

    public Employee(LocalDate dob) {
        this.dob = dob;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) 
    { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public LocalDate getdob() { return dob; }
    public void setdob(LocalDate dateOfBirth) { this.dob = dob; }

    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return "Employee { " +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", dateOfBirth=" + dob +
                ", salary=" + salary +
                ", address='" + address + '\'' +
                " }";
    }

   
}
