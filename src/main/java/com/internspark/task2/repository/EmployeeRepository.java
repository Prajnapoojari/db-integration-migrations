package com.internspark.task2.repository;

import com.internspark.task2.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Sample query: find all employees in a given department by name
    @Query("SELECT e FROM Employee e WHERE e.department.name = :deptName")
    List<Employee> findByDepartmentName(String deptName);

    // Sample query: average salary per department
    @Query("SELECT e.department.name, AVG(e.salary) FROM Employee e GROUP BY e.department.name")
    List<Object[]> findAverageSalaryByDepartment();
}
