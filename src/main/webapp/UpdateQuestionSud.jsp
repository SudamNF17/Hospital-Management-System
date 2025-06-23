<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>update a question</title>
	
	<style>
	
	 
    /* Modern Form Styling with Animations */
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
        margin: 0;
        padding: 20px;
    }

    form {
        background: white;
        padding: 30px;
        border-radius: 15px;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        width: 100%;
        max-width: 600px;
        animation: fadeIn 0.8s ease-out;
    }

    table {
        width: 100%;
        border-collapse: collapse;
    }

    tr:not(:last-child) {
        margin-bottom: 20px;
    }

    td {
        padding: 12px 0;
    }

    td:first-child {
        font-weight: 600;
        color: #2c3e50;
        width: 25%;
    }

    input[type="text"] {
        width: 100%;
        padding: 12px 15px;
        border: 2px solid #e0e0e0;
        border-radius: 8px;
        font-size: 16px;
        transition: all 0.3s ease;
        box-sizing: border-box;
    }

    input[type="text"]:focus {
        border-color: #3498db;
        box-shadow: 0 0 0 3px rgba(52, 152, 219, 0.2);
        outline: none;
        transform: translateY(-2px);
    }

    input[type="submit"] {
        background: linear-gradient(135deg, #3498db 0%, #2c3e50 100%);
        color: white;
        border: none;
        padding: 14px 20px;
        border-radius: 8px;
        cursor: pointer;
        font-size: 16px;
        font-weight: 600;
        width: 100%;
        transition: all 0.3s ease;
        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    }

    input[type="submit"]:hover {
        transform: translateY(-3px);
        box-shadow: 0 6px 12px rgba(0, 0, 0, 0.15);
        background: linear-gradient(135deg, #2980b9 0%, #1a252f 100%);
    }

    /* Animations */
    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(20px); }
        to { opacity: 1; transform: translateY(0); }
    }

    /* Responsive Design */
    @media (max-width: 600px) {
        form {
            padding: 20px;
        }
        td {
            display: block;
            width: 100% !important;
        }
        td:first-child {
            padding-bottom: 5px;
        }
    }
</style>
	
	





</head>
<body>
<%
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String subject = request.getParameter("subject");
		String message = request.getParameter("message");
	%>
	
	<form action="UpdateServlet" method="post">
		<table>
			<tr>
				<td>ID:</td>
				<td><input type="text" name="id" value="<%=id%>" readonly></td>
			</tr>
			<tr>
				<td>Name:</td>
				<td><input type="text" name="name" value="<%=name%>" required></td>
			</tr>
			<tr>
				<td>Email:</td>
				<td><input type="text" name="email" value="<%=email%>" required></td>
			</tr>
			<tr>
				<td>Subject:</td>
				<td><input type="text" name="subject" value="<%=subject%>" required></td>
			</tr>
			<tr>
				<td>Message:</td>
				<td><input type="text" name="message" value="<%=message%>" required></td>
			</tr>
			
			<tr>
				<td colspan="2"><input type="submit" name="submit"></td>
				
			</tr>
		</table>
	</form>
	

</body>
</html>