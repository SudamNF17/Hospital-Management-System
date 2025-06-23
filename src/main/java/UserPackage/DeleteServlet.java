package UserPackage;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");  // Get user ID from request
        if (idParam != null) {
            int userId = Integer.parseInt(idParam);  // Convert to integer
            boolean isDeleted = UserController.deleteUser(userId);  // Delete user

            if (isDeleted) {
                response.sendRedirect("adminProfile.jsp");  // Redirect back to Admin Profile
            } else {
                response.getWriter().println("<script>alert('Failed to delete user');window.location.href='adminProfile.jsp'</script>");
            }
        } else {
            response.getWriter().println("<script>alert('Invalid user ID');window.location.href='adminProfile.jsp'</script>");
        }
    }
}
