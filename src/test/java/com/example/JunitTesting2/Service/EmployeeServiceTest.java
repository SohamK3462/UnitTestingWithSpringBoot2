package com.example.JunitTesting2.Service;

import com.example.JunitTesting2.Entity.Employee;
import com.example.JunitTesting2.Repo.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repo;

    @InjectMocks
    private EmployeeService service;

    @Test
    public void testGetEmployeeById_ReturnsEmployee() {
        Employee emp = new Employee(1L, "John", "HR");
        when(repo.findById(1L)).thenReturn(Optional.of(emp));

        ResponseEntity<Employee> response = service.getEmployeeById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("John", response.getBody().getName());
        assertEquals("HR", response.getBody().getDepartment());
    }

    @Test
    public void testGetEmployeeById_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        ResponseEntity<Employee> response = service.getEmployeeById(1L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    public void testGetEmployeesByDepartment_ReturnsList() {

        List<Employee> employees = Arrays.asList(
                new Employee(1L, "John", "HR"),
                new Employee(2L, "Jane", "HR")
        );
        when(repo.findByDepartment("HR")).thenReturn(employees);

        List<Employee> result = service.getEmployeesByDepartment("HR");

        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getName());
        assertEquals("Jane", result.get(1).getName());
    }
}

