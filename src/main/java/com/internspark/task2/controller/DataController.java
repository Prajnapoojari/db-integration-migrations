package com.internspark.task2.controller;

import com.internspark.task2.entity.Department;
import com.internspark.task2.entity.Employee;
import com.internspark.task2.repository.DepartmentRepository;
import com.internspark.task2.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Simple read endpoints purely to prove the migrated + seeded data
 * is reachable through Spring Data JPA. Take a screenshot of these
 * responses as evidence for your Task 2 submission doc.
 */
@RestController
@RequestMapping("/api/data")
@RequiredArgsConstructor
public class DataController {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @GetMapping("/departments")
    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    @GetMapping("/employees/by-department/{deptName}")
    public List<Employee> getByDepartment(@PathVariable String deptName) {
        return employeeRepository.findByDepartmentName(deptName);
    }

    @GetMapping("/employees/avg-salary-by-department")
    public List<Map<String, Object>> getAvgSalaryByDepartment() {
        return employeeRepository.findAverageSalaryByDepartment().stream()
                .map(row -> Map.of("department", row[0], "averageSalary", row[1]))
                .toList();
    }
}
