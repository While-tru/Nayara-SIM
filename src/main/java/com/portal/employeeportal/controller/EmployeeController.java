/*package com.portal.employeeportal.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portal.employeeportal.entity.Employee;
import com.portal.employeeportal.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")  // allows calls from your HTML page
public class EmployeeController {

    private final EmployeeRepository repo;

    public EmployeeController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    // get single employee by emp_id
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable("id") Integer id) {
        return repo.findByEmpId(id);
    }
}*/

@GetMapping("/test")
public String test() {
    return "OK";
}