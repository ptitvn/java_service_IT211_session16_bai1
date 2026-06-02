package com.example.bai1.controller;


import com.example.bai1.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1, "Nguyễn Công Hướng", 5000.0),
                new Employee(2, "Phạm Tuấn Bình", 5000.0),
                new Employee(3, "Nguyễn Văn A", 3000.0)
        );
    }
}
