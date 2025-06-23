<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f5f5f5;
        margin: 20px;
        padding: 0;
    }
    
    h1 {
        color: #333;
        text-align: center;
        margin-bottom: 20px;
    }
    
    form {
        max-width: 600px;
        margin: 0 auto;
        background: white;
        padding: 20px;
        border-radius: 5px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
    
    label {
        display: block;
        margin-bottom: 5px;
        font-weight: bold;
    }
    
    input[type="text"],
    input[type="number"],
    select {
        width: 100%;
        padding: 8px;
        margin-bottom: 15px;
        border: 1px solid #ddd;
        border-radius: 4px;
        box-sizing: border-box;
    }
    
    input[type="text"][readonly] {
        background-color: #f0f0f0;
    }
    
    input[type="submit"] {
        background-color: #4CAF50;
        color: white;
        padding: 10px 15px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        font-size: 16px;
    }
    
    input[type="submit"]:hover {
        background-color: #45a049;
    }
    
    br {
        margin-bottom: 10px;
    }
</style>


</head>
<body>
<h1>Update ward details</h1>

	<%
		String wardid = request.getParameter("wardid");
		String wardname = request.getParameter("wardname");
		String roomnumber = request.getParameter("roomnumber");
		String type = request.getParameter("type");
		String capacity = request.getParameter("capacity");
		String status = request.getParameter("status");

	%>

 <form action="WardUpdateServlet" method="post">
 
 		<label>Ward Id:</label><br>
		<td><input type="text" name="id" value="<%=wardid%>" readonly></td><br><br>
				
        <label>Ward Name:</label><br>
        <input type="text" name="wardname" value="<%=wardname%>" required><br><br>

        <label>Room Number:</label><br>
        <input type="text" name="roomnumber" value="<%=roomnumber%>" required><br><br>

        <label>Type:</label><br>
        <select name="type" value="<%=type%>" required>
            <option value="ICU">ICU</option>
            <option value="General">General</option>
            <option value="Private">Private</option>
            <option value="Maternity">Maternity</option>
            <option value="Pediatrics">Pediatrics</option>
            <option value="Isolation">Isolation</option>
            <option value="Recovery">Recovery</option>
        </select><br><br>

        <label>Capacity:</label><br>
        <input type="number" name="capacity" min="1" value="<%=capacity%>" required><br><br>

        <label>Status:</label><br>
        <select name="status" value="<%=status%>" required>
            <option value="Available">Available</option>
            <option value="Occupied">Occupied</option>
        </select><br><br>

        <input type="Submit" value="Update">
    </form>
</body>
</html>