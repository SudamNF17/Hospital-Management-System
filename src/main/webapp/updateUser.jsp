<%@ page import="UserPackage.UserController, UserPackage.UserModel" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Update User</title>
        <link rel="stylesheet" type="text/css" href="styles/updateUser.css">
    
</head>
<body>
    <h2>Update User Details</h2>

    <%
        int userId = Integer.parseInt(request.getParameter("id"));
        UserModel user = UserController.getUserById(userId);
        
        if (user == null) {
            response.sendRedirect("adminProfile.jsp");
            return;
        }
    %>

    <form action="UpdateUserServlet" method="post">
        <input type="hidden" name="id" value="<%= user.getId() %>">
        Name: <input type="text" name="name" value="<%= user.getName() %>" required><br>
        Email: <input type="email" name="email" value="<%= user.getEmail() %>" required><br>
        Password: <input type="password" name="password" placeholder="Enter new password"><br>
        Phone: <input type="text" name="phone" value="<%= user.getPhone() %>" required><br>
        Role: 
        <select name="role">
            <option value="doctor" <%= user.getRole().equals("doctor") ? "selected" : "" %>>Doctor</option>
            <option value="patient" <%= user.getRole().equals("patient") ? "selected" : "" %>>Patient</option>
            <option value="admin" <%= user.getRole().equals("admin") ? "selected" : "" %>>Admin</option>
        </select><br>
        
        <input type="submit" value="Update">
    </form>

    <a href="AdminProfileServlet">Back to Admin Profile</a>
</body>
</html>
