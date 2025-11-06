package com.example.unitTestSping.controller;


import com.example.unitTestSping.model.Employee;
import com.example.unitTestSping.service.EmployeeServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeServiceImpl employeeService;


        @GetMapping("/{id}")
        public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
            Employee employee = employeeService.getEmployeeById(id);
            return ResponseEntity.ok(employee);
        }

        @GetMapping("/department/{dept}")
        public ResponseEntity<List<Employee>> getEmployeeByDept(@PathVariable String dept) {
            List<Employee> employees = employeeService.getAllEmployeeByDept(dept);
            return ResponseEntity.ok(employees);
        }
    }


