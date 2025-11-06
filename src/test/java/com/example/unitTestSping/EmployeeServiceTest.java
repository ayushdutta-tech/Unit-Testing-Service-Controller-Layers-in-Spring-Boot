package com.example.unitTestSping;

import com.example.unitTestSping.model.Employee;
import com.example.unitTestSping.repository.EmployeeRepository;
import com.example.unitTestSping.service.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    public EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee employee;
    @BeforeEach
    void setUp() {
        employee = new Employee(1L,"Test","GET");
    }

    @Test
    void getEmployeeByIdValid() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee found = employeeService.getEmployeeById(1L);

        assertEquals("Test", found.getName());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    void getEmployeeByIdInvalid() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> employeeService.getEmployeeById(1L));
    }


    @Test
    void getEmployeesByDeptValid() {
        List<Employee> employees = List.of(employee);
        when(employeeRepository.findByDepartment("GET")).thenReturn(employees);

        List<Employee> result = employeeService.getAllEmployeeByDept("GET");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test", result.get(0).getName());
        verify(employeeRepository, times(1)).findByDepartment("GET");
    }
}
