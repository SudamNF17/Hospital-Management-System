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


@WebServlet("/WardGetAllServlet")
public class WardGetAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List <WardModel> allWard = WardController.getAllWard();
		request.setAttribute("allWard", allWard);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("Wardinfo.jsp");
		dispatcher.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request,response);
	}

}
