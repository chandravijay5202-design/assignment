package com.learn.controller;

import com.learn.dto.ApiResponse;
import com.learn.dto.EmployeeDTO;
import com.learn.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee Management", description = "APIs for managing employee records")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    @Operation(summary = "Add a new employee")
    public ResponseEntity<ApiResponse<String>> addEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        employeeService.addEmployee(employeeDTO);
        ApiResponse<String> response = new ApiResponse<>(true, "Employee Added Successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get employee by ID")
    public ResponseEntity<ApiResponse<EmployeeDTO>> getEmployeeById(@PathVariable Integer id) {
        EmployeeDTO employee = employeeService.getEmployeeById(id);
        ApiResponse<EmployeeDTO> response = new ApiResponse<>(true, "Employee Retrieved Successfully", employee);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<?> getAllEmployees(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false, defaultValue = "employeeId") String sortBy) {

        if (page != null && size != null) {
            Page<EmployeeDTO> paginatedResult = employeeService.getEmployeesPaginated(page, size, sortBy);
            ApiResponse<Page<EmployeeDTO>> response = new ApiResponse<>(true, "Employees Retrieved Successfully", paginatedResult);
            return ResponseEntity.ok(response);
        }

        List<EmployeeDTO> employees = employeeService.getAllEmployees();
        ApiResponse<List<EmployeeDTO>> response = new ApiResponse<>(true, "Employees Retrieved Successfully", employees);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    @Operation(summary = "Update an existing employee")
    public ResponseEntity<ApiResponse<EmployeeDTO>> updateEmployee(
            @PathVariable Integer id,
            @Valid @RequestBody EmployeeDTO employeeDTO) {
        EmployeeDTO updated = employeeService.updateEmployee(id, employeeDTO);
        ApiResponse<EmployeeDTO> response = new ApiResponse<>(true, "Employee Updated Successfully", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an employee by ID")
    public ResponseEntity<ApiResponse<String>> deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployee(id);
        ApiResponse<String> response = new ApiResponse<>(true, "Employee Deleted Successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/department/{department}")
    @Operation(summary = "Get employees by department")
    public ResponseEntity<ApiResponse<List<EmployeeDTO>>> getByDepartment(@PathVariable String department) {
        List<EmployeeDTO> employees = employeeService.getEmployeesByDepartment(department);
        ApiResponse<List<EmployeeDTO>> response = new ApiResponse<>(true, "Employees Retrieved Successfully", employees);
        return ResponseEntity.ok(response);
    }
}
