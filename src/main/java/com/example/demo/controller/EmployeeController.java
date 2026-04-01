package com.example.demo.controller;

import com.example.demo.model.ApiResponse;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Api/V1/Employee")
public class EmployeeController {
    private EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
//    Get/all don't message
        /*@GetMapping("/all")
          public List<Employee> getEmployee()
        {
        return employeeService.getEmployee();
    } */


//    get/all with respone message
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Employee> >>getAllEmployee(){
        List<Employee> employees = employeeService.getEmployee();

        ApiResponse<List<Employee>> reponse = new ApiResponse<>(
                true,"success",employees
        );
        return ResponseEntity.ok(reponse);
    }


    @GetMapping("/getById/{id}")
    public ResponseEntity<ApiResponse<Employee>> getEmployeeById(@PathVariable long id) {
        Employee employee = employeeService.getEmployeeById(id);

        if (employee == null) {
            return ResponseEntity.status(404).body(new ApiResponse<>(
                    false,
                    "Employee not found",
                    null
            ));
        }

        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Employee " + id + " fetched successfully",
                employee
        ));
    }

//    addEmployee
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Employee>> addEmployee(@RequestBody Employee employee){
        Employee savedEmployee = employeeService.addEmployee(employee);
        ApiResponse<Employee> reponse = new ApiResponse<>(
                true,"Product added succesful",savedEmployee
        );
        return ResponseEntity.ok(reponse);
    }

//    delete
    @DeleteMapping("ById/{id}")
    public ResponseEntity<ApiResponse<Employee>> deleteEmployeeById(@PathVariable long id){
        Employee employee = employeeService.getEmployeeById(id);

        if (employee == null) {
            return ResponseEntity.status(404).body(new ApiResponse<>(
                    false,
                    "Employee not found",
                    null
            ));
        }
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Employee deleted successfully",
                employee
        ));
    }
//    update
    @PutMapping("ById/{id}")
    public ResponseEntity<ApiResponse<Employee>> updateEmployee(@PathVariable long id, @RequestBody Employee employee){
        Employee updatedEmployeeEmployee = employeeService.updateEmployee(id, employee);

        if(updatedEmployeeEmployee == null) {
            return ResponseEntity.status(404).body(new ApiResponse<>(
                    false,
                    "Employee not found",
                    null
            ));
        }
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Employee updated successfully",
                updatedEmployeeEmployee
        ));
    }

}
