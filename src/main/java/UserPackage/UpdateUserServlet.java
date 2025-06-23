package UserPackage;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateUserServlet")
public class UpdateUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String role = request.getParameter("role");

        boolean isUpdated = UserController.updateUser(id, name, email, password, phone, role);

        if (isUpdated) {
            // Redirect to AdminProfileServlet to refresh user list
            response.sendRedirect("AdminProfileServlet"); 
        } else {
            response.getWriter().println("<script>alert('Update Failed');window.location.href='UpdateUser.jsp?id=" + id + "';</script>");
        }
    }
}
