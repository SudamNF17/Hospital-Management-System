// AdminProfileServlet.java
package UserPackage;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AdminProfileServlet")
public class AdminProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<UserModel> users = UserController.getAllUsers();  // Get all users
        request.setAttribute("users", users);  // Send to JSP
        request.getRequestDispatcher("adminProfile.jsp").forward(request, response);  
    }
}
