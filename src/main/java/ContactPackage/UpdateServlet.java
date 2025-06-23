package ContactPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ContactPackage.ContactController;
import ContactPackage.ContactModel;


@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id= request.getParameter("id");
		String name= request.getParameter("name");
		String email= request.getParameter("email");
		String subject= request.getParameter("subject");
		String message= request.getParameter("message");
		
		boolean isTrue;
		isTrue = ContactController.updatedata(id, name, email, subject, message);
		
		if(isTrue == true) {
			List<ContactModel> contactdetails = ContactController.getById(id);
			request.setAttribute("contactdetails", contactdetails);
			
			String alertMassage = "Data Update Successfull!!!";
			response.getWriter().println("<script> alert('"+alertMassage+"'); window.location.href='GetAllServlet'</script>");
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
			
		}
	}

}
