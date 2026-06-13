package com.learnre.pository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.entity.Employee;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    public boolean existsByEmail(String email);
    public boolean existsByEmailAndEmployeeIdNot(String email, Integer employeeId);
    public List<Employee> findByDepartmentIgnoreCase(String department);
    public Optional<Employee> findByEmail(String email);
}
