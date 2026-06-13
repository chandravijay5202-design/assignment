<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: #f0f4f8; }
        .card { border: none; border-radius: 16px; box-shadow: 0 4px 24px rgba(0,0,0,0.10); }
        .card-header { background: #4f46e5; border-radius: 16px 16px 0 0 !important; }
        .btn-primary { background: #4f46e5; border-color: #4f46e5; }
        .btn-primary:hover { background: #3730a3; border-color: #3730a3; }
        .form-control:focus, .form-select:focus { border-color: #4f46e5; box-shadow: 0 0 0 0.2rem rgba(79,70,229,.25); }
    </style>
</head>
<body>
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-header py-3">
                    <h4 class="text-white text-center mb-0">&#127891; Student Registration</h4>
                </div>
                <div class="card-body p-4">
                    <form:form action="saveStudent" method="post" modelAttribute="student">
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Student ID</label>
                            <form:input path="studentId" cssClass="form-control" placeholder="Enter Student ID"/>
                            <form:errors path="studentId" cssClass="text-danger small"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Student Name</label>
                            <form:input path="studentName" cssClass="form-control" placeholder="Enter Full Name"/>
                            <form:errors path="studentName" cssClass="text-danger small"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Course</label>
                            <form:select path="course" cssClass="form-select">
                                <form:option value="" label="-- Select Course --"/>
                                <form:options items="${courses}"/>
                            </form:select>
                            <form:errors path="course" cssClass="text-danger small"/>
                        </div>
                        <div class="mb-4">
                            <label class="form-label fw-semibold">Email Address</label>
                            <form:input path="email" cssClass="form-control" placeholder="Enter Email"/>
                            <form:errors path="email" cssClass="text-danger small"/>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary btn-lg">Register Student</button>
                            <a href="students" class="btn btn-outline-secondary">View All Students</a>
                        </div>
                    </form:form>
                </div>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
