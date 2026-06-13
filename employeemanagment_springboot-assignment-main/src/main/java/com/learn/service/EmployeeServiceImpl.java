package com.learn.service;

import com.learn.dto.EmployeeDTO;
import com.learn.entity.Employee;
import com.learn.exception.DuplicateEmailException;
import com.learn.exception.EmployeeNotFoundException;
import com.learn.exception.InvalidSalaryException;
import com.learnre.pository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    private EmployeeDTO toDTO(Employee emp) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmployeeId(emp.getEmployeeId());
        dto.setEmployeeName(emp.getEmployeeName());
        dto.setDepartment(emp.getDepartment());
        dto.setEmail(emp.getEmail());
        dto.setSalary(emp.getSalary());
        return dto;
    }

    private Employee toEntity(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setEmployeeName(dto.getEmployeeName());
        emp.setDepartment(dto.getDepartment());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());
        return emp;
    }

   
    @Override
    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {

        if (employeeDTO.getSalary() < 10000) {
            throw new InvalidSalaryException("Salary must be at least ₹10,000");
        }
        if (employeeRepository.existsByEmail(employeeDTO.getEmail())) {
            throw new DuplicateEmailException("Email already exists: " + employeeDTO.getEmail());
        }

        Employee saved = employeeRepository.save(toEntity(employeeDTO));
        return toDTO(saved);
    }

    @Override
    public EmployeeDTO getEmployeeById(Integer id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found"));
        return toDTO(emp);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO updateEmployee(Integer id, EmployeeDTO employeeDTO) {

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found"));

        if (employeeDTO.getSalary() < 10000) {
            throw new InvalidSalaryException("Salary must be at least ₹10,000");
        }

        if (employeeRepository.existsByEmailAndEmployeeIdNot(employeeDTO.getEmail(), id)) {
            throw new DuplicateEmailException("Email already exists: " + employeeDTO.getEmail());
        }

        existing.setEmployeeName(employeeDTO.getEmployeeName());
        existing.setDepartment(employeeDTO.getDepartment());
        existing.setEmail(employeeDTO.getEmail());
        existing.setSalary(employeeDTO.getSalary());

        return toDTO(employeeRepository.save(existing));
    }

    @Override
    public void deleteEmployee(Integer id) {
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found");
        }
        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeDTO> getEmployeesByDepartment(String department) {
        List<Employee> employees = employeeRepository.findByDepartmentIgnoreCase(department);
        if (employees.isEmpty()) {
            throw new EmployeeNotFoundException("No employees found in department: " + department);
        }
        return employees.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public Page<EmployeeDTO> getEmployeesPaginated(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return employeeRepository.findAll(pageable).map(this::toDTO);
    }
}
