package com.example.demo.service.Impl;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepo;
import com.example.demo.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepo employeeRepo;
    public EmployeeServiceImpl(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }
    @Override
    public List<Employee> getEmployee() {
        return employeeRepo.findAll();
    }
    @Override
    public Employee getEmployeeById(long id) {
        return employeeRepo.findById(id);
    }
    @Override
    public Employee  addEmployee(Employee employee) {
        employeeRepo.addEmployee(employee);
        return employee;
    }
    @Override
    public void deleteEmployee(long id) {
        employeeRepo.deleteEmployeeById(id);
    }
    @Override
    public Employee updateEmployee(long id,Employee employee) {
        Employee employee1 = employeeRepo.findById(id);

        if(employee1==null){
            return null;
        }

        employee.setId(id);
        employeeRepo.updateEmployeeById(employee);
        return employee;

    }

}
