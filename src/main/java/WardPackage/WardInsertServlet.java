package WardPackage;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import WardPackage.WardController;


@WebServlet("/WardInsertServlet")
public class WardInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String wardname= request.getParameter("wardname");
		String roomnumber= request.getParameter("roomnumber");
		String type= request.getParameter("type");
		String capacity= request.getParameter("capacity");
		String status= request.getParameter("status");

		boolean isTrue;
		
		isTrue = WardController.insertdata(wardname, roomnumber, type, capacity,status);
		
		if(isTrue == true) {
			String alertMassage = "Data Insert Successfull";
			response.getWriter().println("<script> alert('"+alertMassage+"'); window.location.href='WardGetAllServlet'</script>");
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
			
		}
	}
	
}


