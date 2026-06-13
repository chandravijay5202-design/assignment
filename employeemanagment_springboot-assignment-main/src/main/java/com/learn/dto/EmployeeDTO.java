package com.learn.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Integer employeeId;

    @NotBlank(message = "Employee name is required")
    private String employeeName;

    private String department;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Salary is required")
    @DecimalMin(value = "10000.0", inclusive = true, message = "Salary must be at least ₹10,000")
    private Double salary;
}
