package Chenuka.userservlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/DeleteUserServlet")
public class DeleteUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve the user ID from the request
        String userId = request.getParameter("id");

        // Attempt to delete the user
        boolean isDeleted = false;
		isDeleted = Chenuka.service.UserService.deleteData(userId);

        if (isDeleted) {
            // user successfully deleted
            response.getWriter().println("<script>alert('User deleted successfully!');window.location.href='login.jsp';</script>");
        } else {
            // Failed to delete the user
            response.getWriter().println("<script>alert('Failed to delete the User. Please try again.');window.history.back();</script>");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Optionally, redirect GET requests to the doPost method
             doPost(request, response);
        } catch (ServletException | IOException e) {
             e.printStackTrace(); // Log the exception
            throw e; // Rethrow to let the container handle it properly
        }
    }

}