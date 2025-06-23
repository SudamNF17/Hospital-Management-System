package WardPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import WardPackage.WardController;
import WardPackage.WardModel;


@WebServlet("/WardUpdateServlet")
public class WardUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String wardid= request.getParameter("wardid");
		String wardname= request.getParameter("wardname");
		String roomnumber= request.getParameter("roomnumber");
		String type= request.getParameter("type");
		String capacity= request.getParameter("capacity");
		String status= request.getParameter("status");

		
		boolean isTrue;
		isTrue = WardController.updatedata(wardid, wardname, roomnumber, type, capacity, status);
		
		if(isTrue == true) {
			List<WardModel> warddetails = WardController.getById(wardid);
			request.setAttribute("warddetails", warddetails);
			
			String alertMassage = "Data Update Successfull!!!";
			response.getWriter().println("<script> alert('"+alertMassage+"'); window.location.href='WardGetAllServlet'</script>");
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
			
		}
	}

}
