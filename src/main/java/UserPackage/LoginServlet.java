package UserPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String gmail = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // Validate the login credentials
            List<UserModel> userlogin = UserController.loginValidate(gmail, password);
            
            if (userlogin != null && !userlogin.isEmpty()) {
                // User login success: Store user in session
                request.getSession().setAttribute("user", userlogin.get(0));
                
                // Debug: Verify user information
                System.out.println("User logged in: " + userlogin.get(0).getName());
                
                // Check if the user is an admin
                if ("admin".equalsIgnoreCase(userlogin.get(0).getRole())) {
                    // Redirect to admin profile page
                    response.sendRedirect("AdminProfileServlet");
                } else {
                    // Redirect to regular profile page
                    response.sendRedirect("ProfileServlet");
                }
            } else {
                // Invalid credentials, show error message
                String alertMessage = "Invalid Credentials, please try again";
                response.getWriter().println("<script>alert('"+alertMessage+"');window.location.href='login.jsp'</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
