<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Appointment List</title>
<style>
	 

    body {
        font-family: Arial, sans-serif;
        background: #f2f6fc;
        padding: 40px;
    }

    table {
        width: 90%;
        margin: 0 auto;
        border-collapse: collapse;
        box-shadow: 0 8px 16px rgba(0,0,0,0.1);
        animation: fadeIn 1s ease-in-out;
        background-color: #ffffff;
        border-radius: 10px;
        overflow: hidden;
    }

    th, td {
        padding: 14px 20px;
        text-align: center;
        border-bottom: 1px solid #e0e0e0;
        transition: background-color 0.3s ease;
    }

    th {
        background-color: #4a90e2;
        color: white;
    }

    tr:hover {
        background-color: #f1f9ff;
        transform: scale(1.01);
        transition: all 0.2s ease-in-out;
    }

    td:last-child {
        display: flex;
        justify-content: center;
        gap: 10px;
    }

    button {
        padding: 6px 12px;
        border: none;
        border-radius: 4px;
        background-color: #4CAF50;
        color: white;
        cursor: pointer;
        transition: background-color 0.3s ease;
    }

    button:hover {
        background-color: #45a049;
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(20px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>
</head>
<body>
    <h2 style="text-align: center; color: #333;">Appointment List</h2>

    <table>
        <tr>
            <th>ID</th>
            <th>Patient Name</th>
            <th>Age</th>
            <th>Phone</th>
            <th>Doctor Name</th>
            <th>Date</th>
            <th>Action</th>
        </tr>
        <c:forEach var="appoinment" items="${allAppointment}">
            <tr>
                <td>${appoinment.id}</td>
                <td>${appoinment.patientname}</td>
                <td>${appoinment.age}</td>
                <td>${appoinment.phone}</td>
                <td>${appoinment.doctorname}</td>
                <td>${appoinment.date}</td>
                <td>
				<a href="UpdateAppointment.jsp?id=${appoinment.id}&patientname=${appoinment.patientname}&age=${appoinment.age}&phone=${appoinment.phone}&doctorname=${appoinment.doctorname}&date=${appoinment.date}">
					<button>Update</button>
				</a>
				
				<form action="AppointmentDeleteServlet" method="post">
				<input type="hidden" name="id" value="${appoinment.id}" />
					<button> Delete</button>
				</form>
			</td>
            </tr>
        </c:forEach>
    </table>
    
<div style="text-align: center; margin-top: 20px;">
  <a href="AdminProfileServlet" style="text-decoration: none; color: white; background-color: #007BFF; padding: 8px 16px; border-radius: 4px; font-weight: bold;">Back to Admin Profile</a>
</div>    
    

</body>
</html>
