package com.assignment.repository;

import com.assignment.model.Employee;

public class EmployeeRepository {
    
    // Required for Bonus Task 4 lifecycle logging
    public void init() {
        System.out.println("[LOG] EmployeeRepository bean initialized.");
    }
    
    public void saveEmployee(Employee employee) {
        System.out.println("Employee Added Successfully");
    }
    
    public void displayEmployee(Employee employee) {
        System.out.println("\nEmployee Details");
        System.out.println("-------------------------");
        System.out.println(employee);
    }

    // Required for Bonus Task 4 lifecycle logging
    public void destroy() {
        System.out.println("[LOG] EmployeeRepository bean destroyed.");
    }
}
