package com.learn.service;

import com.learn.dao.EmployeeDAO;
import com.learn.entity.Employee;

import java.util.List;

public class EmployeeService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    public void addEmployee(Employee employee) {
        employeeDAO.addEmployee(employee);
    }

    public Employee getEmployee(int employeeId) {
        Employee employee = employeeDAO.getEmployee(employeeId);
        if (employee == null) {
            System.out.println("Employee not found with ID: " + employeeId);
        }
        return employee;
    }

    public List<Employee> getAllEmployee() {
        return employeeDAO.getAllEmployee();
    }

    public void updateEmployeeSalary(int employeeId, double salary) {
        employeeDAO.updateEmployeeSalary(employeeId, salary);
    }

    public void deleteEmployee(int employeeId) {
        employeeDAO.deleteEmployee(employeeId);
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeDAO.getEmployeesByDepartment(department);
    }

    public List<Employee> getEmployeesPaginated(int pageNumber, int pageSize) {
        return employeeDAO.getEmployeesPaginated(pageNumber, pageSize);
    }

    public List<Employee> searchEmployees(String department, Double minSalary, Double maxSalary) {
        return employeeDAO.searchEmployees(department, minSalary, maxSalary);
    }
}
