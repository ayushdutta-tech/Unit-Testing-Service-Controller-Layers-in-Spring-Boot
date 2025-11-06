package com.example.unitTestSping;

import com.example.unitTestSping.controller.EmployeeController;
import com.example.unitTestSping.exception.EmployeeNotFoundException;
import com.example.unitTestSping.model.Employee;
import com.example.unitTestSping.service.EmployeeService;
import com.example.unitTestSping.service.EmployeeServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.MediaType;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeServiceImpl employeeService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void testGetEmployeeByIdSuccess() throws Exception {
        Employee employee = new Employee(1L, "John Doe", "IT");
        Mockito.when(employeeService.getEmployeeById(1L)).thenReturn(employee);

        mockMvc.perform(MockMvcRequestBuilders.get("/employee/1"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(employee)));
    }

    @Test
    void testGetEmployeeByIdNotFound() throws Exception {
        Mockito.when(employeeService.getEmployeeById(999L))
            .thenThrow(new EmployeeNotFoundException("Employee not found"));
        mockMvc.perform(MockMvcRequestBuilders.get("/employee/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(containsString("Employee not found")));
    }

    @Test
    void testGetEmployeeByDepartmentSuccess() throws Exception {
        List<Employee> employeeList = Arrays.asList(
                new Employee(1L, "Alice", "HR"),
                new Employee(2L, "Bob", "HR")
        );

        Mockito.when(employeeService.getAllEmployeeByDept("HR")).thenReturn(employeeList);

        mockMvc.perform(MockMvcRequestBuilders.get("/employee/department/HR"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(employeeList)));
    }
}
