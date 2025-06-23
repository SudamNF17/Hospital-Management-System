package ContactPackage;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebServlet("/InsertServlet")
public class InsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; // For serialization (best practice in servlets)
    
 
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Getting form data sent from contact.jsp using input 'name' attributes
		String name= request.getParameter("name");
		String email= request.getParameter("email");
		String subject= request.getParameter("subject");
		String message= request.getParameter("message");
		
		boolean isTrue;
		
		// Calling the controller method to insert data into the database
		isTrue = ContactController.insertdata(name, email, subject, message);
		
		if(isTrue == true) {
			String alertMassage = "Data Insert Successfull";
			response.getWriter().println("<script> alert('"+alertMassage+"'); window.location.href='profile.jsp'</script>");
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
			
		}
	}
}
