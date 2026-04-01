package com.example.demo.service;

import com.example.demo.model.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getEmployee();
    public Employee getEmployeeById(long id);
    public Employee  addEmployee(Employee employee);
    public void deleteEmployee(long id);
    public Employee updateEmployee(long id,Employee employee);

}
