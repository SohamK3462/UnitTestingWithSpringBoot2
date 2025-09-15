package com.example.JunitTesting2.Controller;


import com.example.JunitTesting2.Entity.Employee;
import com.example.JunitTesting2.Repo.EmployeeRepository;
import com.example.JunitTesting2.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {
    private final EmployeeService service;
    private final EmployeeRepository repo;

    @Autowired
    public EmployeeController(EmployeeService service, EmployeeRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id){

        return service.getEmployeeById(id.longValue());

    }

    @GetMapping("/employees/department")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@RequestParam String department){
        return ResponseEntity.ok(service.getEmployeesByDepartment(department));
    }

    @PostMapping("/employees/add")
    public ResponseEntity<String> addEmployee(@RequestBody Employee employee){
        repo.save(employee);
        return ResponseEntity.ok("Employee added successfully");
    }

}
