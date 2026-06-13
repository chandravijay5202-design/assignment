<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Students</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: #f0f4f8; }
        .card { border: none; border-radius: 16px; box-shadow: 0 4px 24px rgba(0,0,0,0.10); }
        .card-header { background: #4f46e5; border-radius: 16px 16px 0 0 !important; }
        thead { background: #e0e7ff; }
    </style>
</head>
<body>
<div class="container py-5">
    <div class="card">
        <div class="card-header py-3">
            <h4 class="text-white text-center mb-0">&#128100; Registered Students</h4>
        </div>
        <div class="card-body p-4">
            <c:choose>
                <c:when test="${empty students}">
                    <div class="text-center text-muted py-4">
                        <h5>No students registered yet.</h5>
                    </div>
                </c:when>
                <c:otherwise>
                    <table class="table table-hover align-middle">
                        <thead>
                            <tr>
                                <th>Student ID</th>
                                <th>Name</th>
                                <th>Course</th>
                                <th>Email</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="s" items="${students}">
                                <tr>
                                    <td>${s.studentId}</td>
                                    <td>${s.studentName}</td>
                                    <td><span class="badge bg-primary">${s.course}</span></td>
                                    <td>${s.email}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:otherwise>
            </c:choose>
            <div class="text-center mt-3">
                <a href="register" class="btn btn-primary">Register New Student</a>
            </div>
        </div>
    </div>
</div>
</body>
</html>
