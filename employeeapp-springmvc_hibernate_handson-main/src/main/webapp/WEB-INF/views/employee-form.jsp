<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Registration</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f0f2f5;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .container {
            background: #ffffff;
            padding: 40px 48px;
            border-radius: 12px;
            box-shadow: 0 4px 24px rgba(0, 0, 0, 0.10);
            width: 100%;
            max-width: 480px;
        }

        .header {
            margin-bottom: 32px;
            text-align: center;
        }

        .header h1 {
            font-size: 24px;
            font-weight: 700;
            color: #1a1a2e;
            letter-spacing: -0.5px;
        }

        .header p {
            font-size: 14px;
            color: #6b7280;
            margin-top: 6px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        label {
            display: block;
            font-size: 13px;
            font-weight: 600;
            color: #374151;
            margin-bottom: 6px;
            text-transform: uppercase;
            letter-spacing: 0.5px;
        }

        input[type="text"],
        input[type="number"],
        input[type="email"] {
            width: 100%;
            padding: 11px 14px;
            border: 1.5px solid #d1d5db;
            border-radius: 8px;
            font-size: 15px;
            color: #1a1a2e;
            background: #fafafa;
            transition: border-color 0.2s, box-shadow 0.2s;
            outline: none;
        }

        input[type="text"]:focus,
        input[type="number"]:focus,
        input[type="email"]:focus {
            border-color: #4f46e5;
            box-shadow: 0 0 0 3px rgba(79, 70, 229, 0.12);
            background: #fff;
        }

        .btn-save {
            width: 100%;
            padding: 13px;
            background: #4f46e5;
            color: #fff;
            border: none;
            border-radius: 8px;
            font-size: 15px;
            font-weight: 600;
            cursor: pointer;
            margin-top: 8px;
            letter-spacing: 0.3px;
            transition: background 0.2s, transform 0.1s;
        }

        .btn-save:hover {
            background: #4338ca;
        }

        .btn-save:active {
            transform: scale(0.98);
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            font-size: 14px;
            color: #4f46e5;
            text-decoration: none;
            font-weight: 500;
        }

        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="header">
        <h1>Employee Registration</h1>
        <p>Fill in the details below to save an employee record.</p>
    </div>

    <form:form action="${pageContext.request.contextPath}/employee/save" method="post" modelAttribute="employee">

        <div class="form-group">
            <label for="employeeId">Employee ID</label>
            <form:input path="employeeId" id="employeeId" type="number" placeholder="e.g. 101"/>
        </div>

        <div class="form-group">
            <label for="employeeName">Employee Name</label>
            <form:input path="employeeName" id="employeeName" type="text" placeholder="e.g. John Smith"/>
        </div>

        <div class="form-group">
            <label for="department">Department</label>
            <form:input path="department" id="department" type="text" placeholder="e.g. IT"/>
        </div>

        <div class="form-group">
            <label for="salary">Salary</label>
            <form:input path="salary" id="salary" type="number" placeholder="e.g. 65000"/>
        </div>

        <div class="form-group">
            <label for="email">Email</label>
            <form:input path="email" id="email" type="text" placeholder="e.g. john@gmail.com"/>
        </div>

        <button type="submit" class="btn-save">Save Employee</button>

    </form:form>

    <a href="${pageContext.request.contextPath}/employee/list" class="back-link">← View All Employees</a>
</div>

</body>
</html>
