package com.learn.service;

import org.springframework.data.domain.Page;

import com.learn.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {

    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO);

    public EmployeeDTO getEmployeeById(Integer id);

    public List<EmployeeDTO> getAllEmployees();

    public EmployeeDTO updateEmployee(Integer id, EmployeeDTO employeeDTO);

    public void deleteEmployee(Integer id);

    public List<EmployeeDTO> getEmployeesByDepartment(String department);

    public Page<EmployeeDTO> getEmployeesPaginated(int page, int size, String sortBy);
}
