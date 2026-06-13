package com.assignment.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.assignment.model.Employee;
import com.assignment.service.EmployeeService;

public class MainApp {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
		
		EmployeeService service = context.getBean("employeeService",EmployeeService.class);
		Employee employee = context.getBean("employee1", Employee.class);
		
		service.addEmployee(employee);
		service.displayBulkEmployee();
		context.close();
	}
}
