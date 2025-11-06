package com.example.unitTestSping.service;

import com.example.unitTestSping.model.Employee;
import com.example.unitTestSping.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployeeServiceImpl implements EmployeeService{


    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employee not found with ID: " + id));
    }


    @Override
    public List<Employee> getAllEmployeeByDept(String dept) {
        return employeeRepository.findByDepartment(dept);
    }
}
