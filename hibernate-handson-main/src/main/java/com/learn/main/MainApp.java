package com.learn.main;

import com.learn.config.HibernateUtil;
import com.learn.entity.Employee;
import com.learn.service.EmployeeService;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        System.out.println("========== INSERT OPERATION ==========");
        Employee emp1 = new Employee(0, "Arun", "IT", 55000);
        Employee emp2 = new Employee(0, "Priya", "HR", 48000);
        Employee emp3 = new Employee(0, "Rahul", "IT", 62000);
        Employee emp4 = new Employee(0, "Sneha", "Finance", 51000);
        service.addEmployee(emp1);
        service.addEmployee(emp2);
        service.addEmployee(emp3);
        service.addEmployee(emp4);

        System.out.println("\n========== RETRIEVE ALL EMPLOYEES ==========");
        List<Employee> allEmployees = service.getAllEmployee();
        printEmployeeList(allEmployees);

        System.out.println("\n========== RETRIEVE EMPLOYEE BY ID ==========");
        Employee fetched = service.getEmployee(1);
        if (fetched != null) {
            printEmployee(fetched);
        }

        System.out.println("\n========== UPDATE SALARY ==========");
        service.updateEmployeeSalary(1, 70000);

        System.out.println("\n========== AFTER UPDATE ==========");
        printEmployee(service.getEmployee(1));

        System.out.println("\n========== HQL: SEARCH BY DEPARTMENT (IT) ==========");
        List<Employee> itEmployees = service.getEmployeesByDepartment("IT");
        printEmployeeList(itEmployees);

        System.out.println("\n========== CRITERIA API: SALARY RANGE 50000-65000 ==========");
        List<Employee> filtered = service.searchEmployees(null, 50000.0, 65000.0);
        printEmployeeList(filtered);

        System.out.println("\n========== PAGINATION: PAGE 1, SIZE 2 ==========");
        List<Employee> page1 = service.getEmployeesPaginated(1, 2);
        printEmployeeList(page1);

        System.out.println("\n========== DELETE OPERATION ==========");
        service.deleteEmployee(2);

        System.out.println("\n========== AFTER DELETE ==========");
        printEmployeeList(service.getAllEmployee());

        HibernateUtil.shutdown();
    }

    private static void printEmployee(Employee emp) {
        System.out.println("Employee Details");
        System.out.println("-------------------------");
        System.out.println("Employee Id   : " + emp.getEmployeeId());
        System.out.println("Employee Name : " + emp.getEmployeeName());
        System.out.println("Department    : " + emp.getDepartment());
        System.out.println("Salary        : " + emp.getSalary());
    }

    private static void printEmployeeList(List<Employee> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee emp : list) {
            printEmployee(emp);
            System.out.println();
        }
    }
}
