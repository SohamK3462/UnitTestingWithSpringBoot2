package com.example.JunitTesting2.Controller;

import com.example.JunitTesting2.Entity.Employee;
import com.example.JunitTesting2.Repo.EmployeeRepository;
import com.example.JunitTesting2.Service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import java.util.Arrays;
import java.util.List;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        public EmployeeService employeeService() {
            return mock(EmployeeService.class);
        }
        @Bean
        public EmployeeRepository employeeRepository() {
            return mock(EmployeeRepository.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeService service;

    @Autowired
    private EmployeeRepository repo;

    @Test
    public void testGetEmployeeById_ReturnsJson() throws Exception {
        Employee emp = new Employee(1L, "John", "HR");
        when(service.getEmployeeById(1L)).thenReturn(ResponseEntity.ok(emp));

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John"))
                .andExpect(jsonPath("$.department").value("HR"));
    }

    @Test
    public void testGetEmployeeById_NotFound() throws Exception {
        when(service.getEmployeeById(1L)).thenReturn(ResponseEntity.notFound().build());

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testGetEmployeesByDepartment_ReturnsJsonList() throws Exception {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "John", "HR"),
                new Employee(2L, "Jane", "HR")
        );
        when(service.getEmployeesByDepartment("HR")).thenReturn(employees);

        mockMvc.perform(get("/employees/department")
                        .param("department", "HR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("John"))
                .andExpect(jsonPath("$[1].name").value("Jane"));
    }

    @Test
    public void testAddEmployee_ReturnsSuccessMessage() throws Exception {
        Employee emp = new Employee(1L, "John", "HR");
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(emp);

        mockMvc.perform(post("/employees/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Employee added successfully"));

        verify(repo, times(1)).save(any(Employee.class));
    }
}
