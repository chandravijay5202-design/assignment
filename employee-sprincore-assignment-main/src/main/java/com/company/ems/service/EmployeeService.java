package com.company.ems.service;

import com.company.ems.entity.Employee;

import java.util.List;

public interface EmployeeService {

    public List<Employee> getAllEmployees();
    public Employee getEmployeeById(Integer id);
    public Employee addEmployee(Employee employee);
    public Employee updateEmployee(Integer id, Employee employee);
    public void deleteEmployee(Integer id);
}
