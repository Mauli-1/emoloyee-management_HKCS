
package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.employee.entity.Employee;
import com.employee.service.EmployeeService;

@RestController
@RequestMapping("/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // Add Employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {

        return service.saveEmployee(employee);
    }

    // Get All Employees
    @GetMapping
    public List<Employee> getEmployees() {

        return service.getAllEmployees();
    }

    
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable String id) {

        return service.getEmployeeId(id);
    }

    // Update Employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable String id,
            @RequestBody Employee employee) {

        return service.updateEmployee(id, employee);
    }

   
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable String id) {

        service.deleteEmployee(id);

        return "Employee Deleted Successfully";
    }
}

