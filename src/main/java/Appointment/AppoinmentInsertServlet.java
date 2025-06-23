package Appointment;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebServlet("/AppoinmentInsertServlet")
public class AppoinmentInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String patientname= request.getParameter("patientname");
		String age= request.getParameter("age");
		String phone= request.getParameter("phone");
		String doctorname= request.getParameter("doctorname");
		String date = request.getParameter("date");
				
		boolean isTrue;
		
		isTrue = AppointmentController.insertdata(patientname, age, phone, doctorname,date);
		
		if(isTrue ) {
			String alertMassage = "Thank you! We have received your preferred appointment time. Our team will review it and contact you if any changes are needed.";
			response.getWriter().println("<script> alert('"+alertMassage+"'); window.location.href='profile.jsp'</script>");
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
			
		}
	}

}
