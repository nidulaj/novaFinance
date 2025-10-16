package Chenuka.userservlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the current session, if it exists
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            // Invalidate the session to log out the user
            session.invalidate();
        }

        // Redirect to the login page after logout
        response.sendRedirect("login.jsp");
    }

    // Also handle GET requests for logout via hyperlink
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
             throws ServletException, IOException {
        try {
            doPost(request, response);
        } catch (ServletException | IOException e) {
            e.printStackTrace(); // Log the exception 
             throw e; // Rethrow to let the container handle it appropriately
        }
    }

}
