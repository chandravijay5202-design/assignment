<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee List</title>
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
            padding: 40px 24px;
        }

        .container {
            max-width: 960px;
            margin: 0 auto;
        }

        .page-header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 28px;
        }

        .page-header h1 {
            font-size: 26px;
            font-weight: 700;
            color: #1a1a2e;
            letter-spacing: -0.5px;
        }

        .page-header p {
            font-size: 14px;
            color: #6b7280;
            margin-top: 4px;
        }

        .btn-add {
            padding: 11px 22px;
            background: #4f46e5;
            color: #fff;
            border: none;
            border-radius: 8px;
            font-size: 14px;
            font-weight: 600;
            text-decoration: none;
            cursor: pointer;
            transition: background 0.2s;
            white-space: nowrap;
        }

        .btn-add:hover {
            background: #4338ca;
        }

        .card {
            background: #ffffff;
            border-radius: 12px;
            box-shadow: 0 4px 24px rgba(0, 0, 0, 0.08);
            overflow: hidden;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        thead {
            background: #1a1a2e;
        }

        thead th {
            padding: 14px 20px;
            text-align: left;
            font-size: 12px;
            font-weight: 700;
            color: #a5b4fc;
            text-transform: uppercase;
            letter-spacing: 0.8px;
        }

        tbody tr {
            border-bottom: 1px solid #f3f4f6;
            transition: background 0.15s;
        }

        tbody tr:last-child {
            border-bottom: none;
        }

        tbody tr:hover {
            background: #f8f7ff;
        }

        tbody td {
            padding: 14px 20px;
            font-size: 14px;
            color: #374151;
        }

        .emp-id {
            font-weight: 700;
            color: #4f46e5;
        }

        .emp-name {
            font-weight: 600;
            color: #1a1a2e;
        }

        .dept-badge {
            display: inline-block;
            padding: 3px 10px;
            background: #ede9fe;
            color: #4f46e5;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
        }

        .salary {
            font-weight: 600;
            color: #059669;
        }

        .actions {
            display: flex;
            gap: 8px;
        }

        .btn-edit {
            padding: 6px 14px;
            background: #f0fdf4;
            color: #16a34a;
            border: 1.5px solid #bbf7d0;
            border-radius: 6px;
            font-size: 13px;
            font-weight: 600;
            text-decoration: none;
            transition: background 0.15s;
        }

        .btn-edit:hover {
            background: #dcfce7;
        }

        .btn-delete {
            padding: 6px 14px;
            background: #fff1f2;
            color: #dc2626;
            border: 1.5px solid #fecdd3;
            border-radius: 6px;
            font-size: 13px;
            font-weight: 600;
            text-decoration: none;
            transition: background 0.15s;
        }

        .btn-delete:hover {
            background: #ffe4e6;
        }

        .empty-state {
            padding: 60px 20px;
            text-align: center;
            color: #9ca3af;
        }

        .empty-state p {
            font-size: 15px;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="page-header">
        <div>
            <h1>Employee Records</h1>
            <p>Manage and review all registered employees.</p>
        </div>
        <a href="${pageContext.request.contextPath}/employee/register" class="btn-add">+ Add Employee</a>
    </div>

    <div class="card">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Department</th>
                    <th>Salary</th>
                    <th>Email</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty employees}">
                        <tr>
                            <td colspan="6">
                                <div class="empty-state">
                                    <p>No employees found. Click <strong>+ Add Employee</strong> to get started.</p>
                                </div>
                            </td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="emp" items="${employees}">
                            <tr>
                                <td class="emp-id">${emp.employeeId}</td>
                                <td class="emp-name">${emp.employeeName}</td>
                                <td><span class="dept-badge">${emp.department}</span></td>
                                <td class="salary">&#8377; ${emp.salary}</td>
                                <td>${emp.email}</td>
                                <td>
                                    <div class="actions">
                                        <a href="${pageContext.request.contextPath}/employee/edit/${emp.employeeId}" class="btn-edit">Edit</a>
                                        <a href="${pageContext.request.contextPath}/employee/delete/${emp.employeeId}" class="btn-delete"
                                           onclick="return confirm('Delete this employee?')">Delete</a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>
