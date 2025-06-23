package Appointment;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;




@WebServlet("/AppointmentUpdateServlet")
public class AppointmentUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id= request.getParameter("id");
		String patientname= request.getParameter("patientname");
		String age= request.getParameter("age");
		String phone= request.getParameter("phone");
		String doctorname= request.getParameter("doctorname");
		String date = request.getParameter("date");
		
		boolean isTrue;
		
		isTrue = AppointmentController.updatedata(id,patientname, age, phone, doctorname,date);
		
		if(isTrue ) {
			String alertMassage = "Data Update Successfull!!!";
			response.getWriter().println("<script> alert('"+alertMassage+"'); window.location.href='AppoinmentGetAllServlet'</script>");
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
			
		}
	}

}
