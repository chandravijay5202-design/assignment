package com.assignment.service;

import java.util.List;
import com.assignment.model.Employee;
import com.assignment.repository.EmployeeRepository;

public class EmployeeService {
    private EmployeeRepository employeeRepository;
    private List<Employee> employeeList;

    public EmployeeService() {}

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    // Required if your XML uses <property name="employeeRepository" ... />
    public void setEmployeeRepository(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Required if your XML uses <property name="employeeList" ... />
    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }
    
    public void addEmployee(Employee employee) {
        employeeRepository.saveEmployee(employee);
        employeeRepository.displayEmployee(employee);
    }
    
    public void displayBulkEmployee() {
        if(employeeList != null) {
            System.out.println("\n-----Displaying bulk Collection employee------");
            for(Employee emp: employeeList) {
                System.out.println(emp + "\n---------------");
            }
        }
    }
}
