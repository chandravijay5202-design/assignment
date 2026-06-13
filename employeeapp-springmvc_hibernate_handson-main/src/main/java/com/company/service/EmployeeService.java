package com.company.service;

import com.company.entity.Employee;
import java.util.List;

public interface EmployeeService {

    void saveEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee findEmployeeById(int employeeId);

    void updateEmployee(Employee employee);

    void deleteEmployee(int employeeId);
}
