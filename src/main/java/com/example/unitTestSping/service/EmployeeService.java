package com.example.unitTestSping.service;

import com.example.unitTestSping.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployeeByDept(String dept);
}
