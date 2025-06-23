<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Appointment Form</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: linear-gradient(135deg, #f0f4ff, #d6e0f0);
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        animation: fadeIn 1.5s ease-in-out;
    }

    .form-container {
        background: #ffffff;
        padding: 30px 40px;
        border-radius: 15px;
        box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
        width: 100%;
        max-width: 500px;
        animation: slideUp 1s ease-in-out;
    }

    h2 {
        text-align: center;
        color: #2c3e50;
        margin-bottom: 25px;
    }

    label {
        font-weight: 600;
        margin-bottom: 5px;
        display: block;
        color: #34495e;
    }

    input[type="text"],
    input[type="number"],
    input[type="datetime-local"] {
        width: 100%;
        padding: 10px;
        margin-bottom: 20px;
        border: 1px solid #ccc;
        border-radius: 8px;
        transition: border-color 0.3s;
    }

    input:focus {
        border-color: #3498db;
        outline: none;
    }

    input[type="submit"] {
        width: 100%;
        background: #3498db;
        color: white;
        padding: 12px;
        border: none;
        border-radius: 8px;
        cursor: pointer;
        font-size: 16px;
        transition: background 0.3s ease;
    }

    input[type="submit"]:hover {
        background: #2980b9;
    }

    @keyframes fadeIn {
        from { opacity: 0; }
        to { opacity: 1; }
    }

    @keyframes slideUp {
        from { transform: translateY(30px); opacity: 0; }
        to { transform: translateY(0); opacity: 1; }
    }
</style>
</head>
<body>

<div class="form-container">
	<h2>Fill Your Appointment</h2>
	<form action="AppoinmentInsertServlet" method="post" onsubmit="return validatePhone()">

        <label for="patientname">Patient Name:</label>
        <input type="text" id="patientname" name="patientname" required>

        <label for="age">Age:</label>
        <input type="number" id="age" name="age" required>

        <label for="phone">Phone:</label>
        <input type="text" id="phone" name="phone" required>

        <label for="doctorname">Doctor Name:</label>
        <input type="text" id="doctorname" name="doctorname" required>

        <label for="date">Enter Your Preferred Appointment Date and Time:</label>
        <input type="datetime-local" id="date" name="date">

        <input type="submit" value="Submit">
    </form>
</div>

<script>
  function validatePhone() {
    const phone = document.getElementById("phone").value.trim();
    const phoneRegex = /^\d{10}$/; // Exactly 10 digits

    if (!phoneRegex.test(phone)) {
      alert("❗ Please enter a valid 10-digit phone number (digits only).");
      return false;
    }

    return true; // Phone number is valid
  }
</script>

</body>
</html>
