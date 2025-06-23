<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>

    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="description" content="CareMed demo project">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link rel="stylesheet" type="text/css" href="styles/bootstrap4/bootstrap.min.css">
    <link href="plugins/font-awesome-4.7.0/css/font-awesome.min.css" rel="stylesheet" type="text/css">
    <link rel="stylesheet" type="text/css" href="plugins/OwlCarousel2-2.2.1/owl.carousel.css">
    <link rel="stylesheet" type="text/css" href="plugins/OwlCarousel2-2.2.1/owl.theme.default.css">
    <link rel="stylesheet" type="text/css" href="plugins/OwlCarousel2-2.2.1/animate.css">
    <link rel="stylesheet" type="text/css" href="styles/main_styles.css">
    <link rel="stylesheet" type="text/css" href="styles/responsive.css">

    <style>
    
   	 @keyframes gradientBG {
 		 0% { background-position: 0% 50%; }
 		 50% { background-position: 100% 50%; }
  		 100% { background-position: 0% 50%; }
		}
		
        table {
            width: 80%;
            margin: 200px auto;
            border-collapse: collapse;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            background-color: #fff;
        }

        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }

        th {
            background-color: #007bff;
            color: white;
            text-transform: uppercase;
        }

        tr:hover {
            background-color: #f1f1f1;
        }

        a {
            text-decoration: none;
            color: #007bff;
            font-weight: bold;
        }

        a:hover {
            color: #0056b3;
            text-decoration: underline;
        }
    </style>
</head>

 
 <body>
 
 <div class="super_container">
	
	<!-- Header -->

	<header class="header trans_200">
		
		<!-- Top Bar -->
		<div class="top_bar">
			<div class="container">
				<div class="row">
					<div class="col">
						<div class="top_bar_content d-flex flex-row align-items-center justify-content-start">
							<div class="top_bar_item"><a href="#">FAQ</a></div>
							<div class="top_bar_item"><a href="#">Request an Appointment</a></div>
							<div class="emergencies  d-flex flex-row align-items-center justify-content-start ml-auto">For Emergencies: 011-2343423</div>
						</div>

					</div>
				</div>
			</div>
		</div>

		<!-- Header Content -->
		<div class="header_container">
			<div class="container">
				<div class="row">
					<div class="col">
						<div class="header_content d-flex flex-row align-items-center justify-content-start">
							<nav class="main_nav ml-auto">
								<ul>
									<li><a href="index.jsp">Home</a></li>
									<li><a href="about.jsp">About us</a></li>
									<li><a href="services.jsp">Services</a></li>
									<li><a href="news.jsp">News</a></li>
									<li><a href="contact.jsp">Contact</a></li>
									<li><a href="logout.jsp">Logout</a></li>
									
									
									
								</ul>
							</nav>
							<div class="hamburger ml-auto"><i class="fa fa-bars" aria-hidden="true"></i></div>
						</div>
					</div>
				</div>
			</div>
		</div>
		
	

		<!-- Logo -->
		<div class="logo_container_outer">
			<div class="container">
				<div class="row">
					<div class="col">
						<div class="logo_container">
							<a href="#">
								<div class="logo_content d-flex flex-column align-items-start justify-content-center">
									<div class="logo_line"></div>
									<div class="logo d-flex flex-row align-items-center justify-content-center">
										<div class="logo_text">Care<span>Med</span></div>
										<div class="logo_box">+</div>
									</div>
									<div class="logo_sub">Care Made Hospital</div>
									
								</div>
							</a>
							
						</div>
					</div>
				</div>
			</div>	
		</div>

	</header>
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 

<!-- display the table -->
<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Role</th>
        
    </tr>
    <c:forEach var="user" items="${users}">
        <tr>
            <td>${user.id}</td>
            <td>${user.name}</td>
            <td>${user.email}</td>
            <td>${user.phone}</td>
            <td>${user.role}</td>
            <td>
                <a href="updateUser.jsp?id=${user.id}">Update</a> |
                <a href="DeleteUserServlet?id=${user.id}" onclick="return confirm('Are you sure you want to delete this user?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

<div style="height: 200px; width: 100%; animation: gradientBG 8s ease infinite; background: linear-gradient(-45deg, #007bff, #00c6ff, #00d9a0, #00bfff); background-size: 400% 400%;">
</div>
<div style="display: flex; justify-content: center; align-items: center; height: 100vh;">
    <button style="background-color: #007bff; color: white; border: none; padding: 10px 20px; font-size: 16px; cursor: pointer; border-radius: 5px;" 
        onclick="window.location.href='GetAllServlet';">
        Patients Asked Questions
    </button>
</div>


<div style="height: 200px; width: 100%; animation: gradientBG 8s ease infinite; background: linear-gradient(-45deg, #007bff, #00c6ff, #00d9a0, #00bfff); background-size: 400% 400%;">
</div>


<div style="display: flex; justify-content: center; align-items: center; height: 100vh;">
    <button style="background-color: #007bff; color: white; border: none; padding: 10px 20px; font-size: 16px; cursor: pointer; border-radius: 5px;" 
        onclick="window.location.href='AppoinmentGetAllServlet';">
        New Appoinments
    </button>
</div>

<div style="height: 200px; width: 100%; animation: gradientBG 8s ease infinite; background: linear-gradient(-45deg, #007bff, #00c6ff, #00d9a0, #00bfff); background-size: 400% 400%;">
</div>

<div style="display: flex; justify-content: center; align-items: center; height: 100vh;">
    <button style="background-color: #007bff; color: white; border: none; padding: 10px 20px; font-size: 16px; cursor: pointer; border-radius: 5px;" 
        onclick="window.location.href='ward.jsp';">
        Add Ward Deatails
    </button>
    ||
    <button style="background-color: #007bff; color: white; border: none; padding: 10px 20px; font-size: 16px; cursor: pointer; border-radius: 5px;" 
        onclick="window.location.href='Wardinfo.jsp';">
        Ward Info
    </button>
</div>

<div style="height: 200px; width: 100%; animation: gradientBG 8s ease infinite; background: linear-gradient(-45deg, #007bff, #00c6ff, #00d9a0, #00bfff); background-size: 400% 400%;">
</div>


</body>