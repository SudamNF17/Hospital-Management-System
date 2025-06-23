<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Asked questions</title>
<style>
@keyframes gradientBG {
 		 0% { background-position: 0% 50%; }
 		 50% { background-position: 100% 50%; }
  		 100% { background-position: 0% 50%; }
		}
		
	body {
    font-family: Arial, sans-serif;
    margin: 0;
    padding: 0;
    background-color: #f4f4f4;
    text-align: center;
}
h2 {
    margin-top: 20px;
    color: #333;
}
table {
    width: 80%;
    margin: 20px auto;
    border-collapse: collapse;
    background: white;
    box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
}
th, td {
    padding: 12px;
    border: 1px solid #ddd;
    text-align: left;
}
th {
    background-color: #007bff;
    color: white;
}
tr:nth-child(even) {
    background-color: #f9f9f9;
}
tr:hover {
    background-color: #f1f1f1;
}
button {
    padding: 8px 12px;
    border: none;
    cursor: pointer;
    border-radius: 4px;
    font-size: 14px;
}
a button {
    background-color: #28a745;
    color: white;
}
form button {
    background-color: #dc3545;
    color: white;
}
button:hover {
    opacity: 0.8;
}
</style>



</head>
<body>
		<h2>Question asked By patients</h2>
	<table>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Subject</th>
			<th>Message</th>
			<th>action</th>
			
		</tr>
		<c:forEach var="contact" items="${allContact}">
		<tr>
			<td>${contact.id}</td>
			<td>${contact.name}</td>
			<td>${contact.email}</td>
			<td>${contact.subject}</td>
			<td>${contact.message}</td>
			
			<td>
				<a href="UpdateQuestionSud.jsp?id=${contact.id}&name=${contact.name}&email=${contact.email}&subject=${contact.subject}&message=${contact.message}">
					<button>Update</button>
				</a>
				
				<form action="DeleteQuestionServlet" method="post">
				<input type="hidden" name="id" value="${contact.id}" />
					<button> Delete</button>
				</form>
			</td>
			
			
		</tr>
		</c:forEach>
		
	</table>
	
<div style="text-align: center; margin-top: 20px;">
  <a href="AdminProfileServlet" style="text-decoration: none; color: white; background-color: #007BFF; padding: 8px 16px; border-radius: 4px; font-weight: bold;">Back to Admin Profile</a>
</div>	
	<div style="height: 200px; width: 100%; animation: gradientBG 8s ease infinite; background: linear-gradient(-45deg, #007bff, #00c6ff, #00d9a0, #00bfff); background-size: 400% 400%;">
</div>
	
	
</body>
</html>