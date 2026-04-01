package com.example.demo.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Employee {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private double salary;
    private String department;
    private java.time.LocalDate createdAt;

    // Default Constructor
    public Employee() {
    }

    // Full Constructor
    public Employee(Long id, String firstName, String lastName, String email,
                    double salary, String department) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.salary = salary;
        this.department = department;

    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public java.time.LocalDate getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(java.time.LocalDate createdAt) {
        this.createdAt = createdAt;
    }

}