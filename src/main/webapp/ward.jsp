<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add New Ward</title>
<style>
    /* Modern CSS with Animations */
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: linear-gradient(135deg, #f0f4f8 0%, #d9e2ec 100%);
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
    }

    .container {
        background-color: white;
        border-radius: 12px;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        padding: 30px;
        width: 90%;
        max-width: 600px;
        animation: fadeIn 0.6s ease-out;
    }

    h2 {
        color: #2b6cb0;
        text-align: center;
        margin-bottom: 25px;
        font-size: 28px;
        position: relative;
    }

    h2::after {
        content: '';
        display: block;
        width: 60px;
        height: 3px;
        background: linear-gradient(to right, #4299e1, #3182ce);
        margin: 10px auto 0;
        border-radius: 3px;
    }

    form {
        display: flex;
        flex-direction: column;
    }

    label {
        font-weight: 600;
        color: #4a5568;
        margin-bottom: 8px;
        font-size: 15px;
    }

    input[type="text"],
    input[type="number"],
    select {
        width: 100%;
        padding: 12px 15px;
        border: 2px solid #e2e8f0;
        border-radius: 8px;
        font-size: 15px;
        margin-bottom: 20px;
        transition: all 0.3s ease;
        box-sizing: border-box;
    }

    input[type="text"]:focus,
    input[type="number"]:focus,
    select:focus {
        border-color: #4299e1;
        box-shadow: 0 0 0 3px rgba(66, 153, 225, 0.2);
        outline: none;
        transform: translateY(-2px);
    }

    input[type="submit"] {
        background: linear-gradient(to right, #4299e1, #3182ce);
        color: white;
        border: none;
        padding: 14px;
        border-radius: 8px;
        font-size: 16px;
        font-weight: 600;
        cursor: pointer;
        transition: all 0.3s ease;
        margin-top: 10px;
        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    }

    input[type="submit"]:hover {
        transform: translateY(-3px);
        box-shadow: 0 6px 12px rgba(0, 0, 0, 0.15);
        background: linear-gradient(to right, #3182ce, #2b6cb0);
    }

    /* Animations */
    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(20px); }
        to { opacity: 1; transform: translateY(0); }
    }

    /* Responsive Design */
    @media (max-width: 600px) {
        .container {
            padding: 20px;
            width: 95%;
        }
        
        h2 {
            font-size: 24px;
        }
    }
</style>
</head>
<body>
    <div class="container">
        <h2>Add New Ward</h2>
        <form action="WardInsertServlet" method="post">
            <label>Ward Name:</label>
            <input type="text" name="wardname" required>

            <label>Room Number:</label>
            <input type="text" name="roomnumber" required>

            <label>Type:</label>
            <select name="type" required>
                <option value="ICU">ICU</option>
                <option value="General">General</option>
                <option value="Private">Private</option>
                <option value="Maternity">Maternity</option>
                <option value="Pediatrics">Pediatrics</option>
                <option value="Isolation">Isolation</option>
                <option value="Recovery">Recovery</option>
            </select>

            <label>Capacity:</label>
            <input type="number" name="capacity" min="1" required>

            <label>Status:</label>
            <select name="status" required>
                <option value="Available">Available</option>
                <option value="Occupied">Occupied</option>
            </select>

            <input type="submit" value="Add Ward">
        </form>
    </div>
</body>
</html>