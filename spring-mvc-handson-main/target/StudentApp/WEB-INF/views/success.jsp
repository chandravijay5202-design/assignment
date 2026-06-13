<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Successful</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: #f0f4f8; }
        .card { border: none; border-radius: 16px; box-shadow: 0 4px 24px rgba(0,0,0,0.10); }
        .card-header { background: #16a34a; border-radius: 16px 16px 0 0 !important; }
        .detail-row { border-bottom: 1px solid #e5e7eb; padding: 10px 0; }
        .detail-row:last-child { border-bottom: none; }
        .label { color: #6b7280; font-size: 0.85rem; font-weight: 600; text-transform: uppercase; }
        .value { font-size: 1rem; font-weight: 500; color: #111827; }
    </style>
</head>
<body>
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-header py-3 text-center">
                    <h4 class="text-white mb-0">&#10003; Student Registered Successfully</h4>
                </div>
                <div class="card-body p-4">
                    <h6 class="text-muted mb-3">Student Details</h6>
                    <hr>
                    <div class="detail-row">
                        <div class="label">Student ID</div>
                        <div class="value">${student.studentId}</div>
                    </div>
                    <div class="detail-row">
                        <div class="label">Student Name</div>
                        <div class="value">${student.studentName}</div>
                    </div>
                    <div class="detail-row">
                        <div class="label">Course</div>
                        <div class="value">${student.course}</div>
                    </div>
                    <div class="detail-row">
                        <div class="label">Email</div>
                        <div class="value">${student.email}</div>
                    </div>
                    <div class="d-grid gap-2 mt-4">
                        <a href="register" class="btn btn-primary">Register Another Student</a>
                        <a href="students" class="btn btn-outline-secondary">View All Students</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
