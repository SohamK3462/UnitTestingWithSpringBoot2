package com.example.JunitTesting2.Service;

import com.example.JunitTesting2.Entity.Employee;
import com.example.JunitTesting2.Repo.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repo;

    public ResponseEntity<Employee> getEmployeeById(Long id) {
       return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    public List<Employee> getEmployeesByDepartment(String department){
        return repo.findByDepartment(department);
    }

}
