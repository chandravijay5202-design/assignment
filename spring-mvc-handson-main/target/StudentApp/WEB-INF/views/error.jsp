<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: #f0f4f8; }
        .card { border: none; border-radius: 16px; box-shadow: 0 4px 24px rgba(0,0,0,0.10); }
        .card-header { background: #dc2626; border-radius: 16px 16px 0 0 !important; }
    </style>
</head>
<body>
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-header py-3 text-center">
                    <h4 class="text-white mb-0">&#9888; Something Went Wrong</h4>
                </div>
                <div class="card-body p-4 text-center">
                    <p class="text-danger">${errorMessage}</p>
                    <a href="register" class="btn btn-primary">Go Back</a>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
