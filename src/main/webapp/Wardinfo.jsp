<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ward Information</title>
<style>
    /* Modern CSS with Animations */
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: #f8fafc;
        margin: 0;
        padding: 20px;
    }

    .container {
        max-width: 1200px;
        margin: 0 auto;
        overflow-x: auto;
    }

    h2 {
        color: #2c5282;
        text-align: center;
        margin-bottom: 25px;
        font-size: 28px;
        position: relative;
    }

    h2::after {
        content: '';
        display: block;
        width: 80px;
        height: 4px;
        background: linear-gradient(to right, #4299e1, #2b6cb0);
        margin: 10px auto 0;
        border-radius: 2px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin: 20px 0;
        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        border-radius: 8px;
        overflow: hidden;
        animation: fadeIn 0.6s ease-out;
    }

    th, td {
        padding: 15px;
        text-align: left;
        border-bottom: 1px solid #e2e8f0;
    }

    th {
        background-color: #2b6cb0;
        color: white;
        font-weight: 600;
        text-transform: uppercase;
        font-size: 14px;
    }

    tr:nth-child(even) {
        background-color: #f7fafc;
    }

    tr:hover {
        background-color: #ebf8ff;
        transition: background-color 0.3s ease;
    }

    .action-cell {
        display: flex;
        gap: 10px;
        flex-wrap: wrap;
    }

    button, .btn {
        padding: 8px 16px;
        border: none;
        border-radius: 6px;
        cursor: pointer;
        font-weight: 500;
        transition: all 0.3s ease;
        display: inline-flex;
        align-items: center;
        justify-content: center;
    }

    .btn-update {
        background-color: #4299e1;
        color: white;
        text-decoration: none;
    }

    .btn-update:hover {
        background-color: #3182ce;
        transform: translateY(-2px);
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    }

    .btn-delete {
        background-color: #f56565;
        color: white;
    }

    .btn-delete:hover {
        background-color: #e53e3e;
        transform: translateY(-2px);
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    }

    form {
        margin: 0;
    }

    /* Status indicators */
    .status-available {
        color: #38a169;
        font-weight: 500;
    }

    .status-occupied {
        color: #e53e3e;
        font-weight: 500;
    }

    /* Animations */
    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(20px); }
        to { opacity: 1; transform: translateY(0); }
    }

    /* Responsive Design */
    @media (max-width: 768px) {
        .action-cell {
            flex-direction: column;
        }
        
        th, td {
            padding: 10px 8px;
            font-size: 14px;
        }
    }
</style>
</head>
<body>
    <div class="container">
        <h2>Ward Information</h2>
        <table>
            <thead>
                <tr>
                    <th>Ward ID</th>
                    <th>Ward Name</th>
                    <th>Room number</th>
                    <th>Type</th>
                    <th>Capacity</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="ward" items="${allWard}">
                <tr>
                    <td>${ward.wardid}</td>
                    <td>${ward.wardname}</td>
                    <td>${ward.roomnumber}</td>
                    <td>${ward.type}</td>
                    <td>${ward.capacity}</td>
                    <td class="${ward.status eq 'Available' ? 'status-available' : 'status-occupied'}">
                        ${ward.status}
                    </td>
                    <td class="action-cell">
                        <a href="Updateward.jsp?wardid=${ward.wardid}&wardname=${ward.wardname}&roomnumber=${ward.roomnumber}&type=${ward.type}&capacity=${ward.capacity}&status=${ward.status}"
                           class="btn btn-update">
                            Update
                        </a>
                        <form action="WardDeleteServlet" method="post">
                            <input type="hidden" name="id" value="${ward.wardid}" />
                            <button type="submit" class="btn btn-delete">Delete</button>
                        </form>
                    </td>
                </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>