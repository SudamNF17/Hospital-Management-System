<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: #f2f6fc;
        padding: 40px;
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
    }

    h2 {
        text-align: center;
        color: #333;
        margin-bottom: 30px;
        animation: fadeInDown 0.8s ease-in-out;
    }

    form {
        background: #fff;
        padding: 30px 40px;
        border-radius: 12px;
        box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
        width: 100%;
        max-width: 500px;
        animation: fadeInUp 1s ease-in-out;
    }

    label {
        display: block;
        margin-bottom: 6px;
        font-weight: bold;
        color: #555;
        margin-top: 15px;
    }

    input[type="text"],
    input[type="number"],
    input[type="datetime-local"] {
        width: 100%;
        padding: 10px 12px;
        border: 1px solid #ccc;
        border-radius: 6px;
        margin-bottom: 10px;
        transition: border 0.3s;
    }

    input[type="text"]:focus,
    input[type="number"]:focus,
    input[type="datetime-local"]:focus {
        border-color: #4a90e2;
        outline: none;
    }

    input[type="submit"] {
        background-color: #4CAF50;
        color: white;
        padding: 12px 20px;
        border: none;
        border-radius: 8px;
        cursor: pointer;
        margin-top: 20px;
        width: 100%;
        font-size: 16px;
        transition: background-color 0.3s ease, transform 0.2s ease;
    }

    input[type="submit"]:hover {
        background-color: #45a049;
        transform: scale(1.02);
    }

    @keyframes fadeInUp {
        from {
            opacity: 0;
            transform: translateY(20px);
        }
        to {
            opacity: 1;
            transform: translateY(0);
        }
    }

    @keyframes fadeInDown {
        from {
            opacity: 0;
            transform: translateY(-20px);
        }
        to {
            opacity: 1;
            transform: translateY(0);
        }
    }
</style>

</head>
<body>
<%
		String id = request.getParameter("id");
		String patientname = request.getParameter("patientname");
		String age = request.getParameter("age");
		String phone = request.getParameter("phone");
		String doctorname = request.getParameter("doctorname");
		String date = request.getParameter("date");
	%>
	
	<h2>Update The Appointment Form of Patient</h2>
	<form action="AppointmentUpdateServlet" method="post">
		
		<label for="id">ID:</label>
        <input type="text" id="id" name="id" value="<%=id%>" readonly>
		
        <label for="patientname">Patient Name:</label>
        <input type="text" id="patientname" name="patientname" value="<%=patientname%>" required>

        <label for="age">Age:</label>
        <input type="number" id="age" name="age" value="<%=age%>" required>

        <label for="phone">Phone:</label>
        <input type="text" id="phone" name="phone" value="<%=phone%>" required>

        <label for="doctorname">Doctor Name:</label>
        <input type="text" id="doctorname" name="doctorname" value="<%=doctorname%>" required>

        <label for="date">Appointment Date and Time:</label>
        <input type="datetime-local" id="date" name="date" value="<%=date%>">

        <input type="submit" value="Update">
    </form>
</body>
</html>