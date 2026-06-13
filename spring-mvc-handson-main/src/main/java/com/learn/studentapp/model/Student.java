package com.learn.studentapp.model;

import jakarta.validation.constraints.*;

public class Student {

    @NotNull(message = "Student ID is required")
    @Min(value = 1, message = "Student ID must be greater than 0")
    private Integer studentId;

    @NotBlank(message = "Student Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String studentName;

    @NotBlank(message = "Course is required")
    private String course;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email address")
    private String email;

    public Student() {}

    public Student(Integer studentId, String studentName, String course, String email) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.email = email;
    }

    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Student{studentId=" + studentId + ", studentName='" + studentName
                + "', course='" + course + "', email='" + email + "'}";
    }
}
