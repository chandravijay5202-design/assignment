package com.company.ems.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "EMPLOYEE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EMP_ID")
    private Integer employeeId;

    @Column(name = "EMP_NAME", length = 50, nullable = false)
    private String employeeName;

    @Column(name = "DEPARTMENT", length = 30)
    private String department;

    @Column(name = "EMAIL", length = 50)
    private String email;

    @Column(name = "SALARY")
    private Double salary;
}
