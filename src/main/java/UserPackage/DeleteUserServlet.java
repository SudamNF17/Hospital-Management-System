package UserPackage;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteUserServlet")
public class DeleteUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        boolean isDeleted = UserController.deleteUser(id);

        if (isDeleted) {
            response.sendRedirect("AdminProfileServlet"); // Redirect back to admin profile
        } else {
            response.getWriter().println("<script>alert('Failed to delete user');window.history.back();</script>");
        }
    }
}

