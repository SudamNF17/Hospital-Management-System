package UserPackage;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");

        boolean updateSuccess = UserController.updateUser(id, name, email, password, phone);

        if (updateSuccess) {
            HttpSession session = request.getSession();
            UserModel updatedUser = UserController.getUserById(id);
            session.setAttribute("user", updatedUser);
            response.sendRedirect("profile.jsp?update=success");
        } else {
            response.sendRedirect("updateProfile.jsp?update=failed");
        }
    }
}
