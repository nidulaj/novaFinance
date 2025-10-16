package Chenuka.userservlet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Chenuka.service.UserService;
import Chenuka.usermodel.UserModel;

import java.io.IOException;

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve form data
        String id = request.getParameter("id");
        if (id == null || id.isEmpty()) {
            response.sendRedirect("login.jsp?error=Invalid user ID");
            return;
        }

        // Check if user exists
        Chenuka.usermodel.UserModel currentUser = Chenuka.service.UserService.getUserById(id);
        if (currentUser == null) {
            response.sendRedirect("login.jsp?error=User not found");
            return;
        }

        // Get all form parameters including security fields
        String name = request.getParameter("name");
        String gmail = request.getParameter("gmail");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String securityQuestion = request.getParameter("securityQuestion");
         String securityAnswer = request.getParameter("securityAnswer");

        // Validate required fields
        if ( name == null || name.isEmpty() ||
            gmail == null || gmail.isEmpty() ||
            password == null || password.isEmpty() ||
            phone == null || phone.isEmpty() ||
            securityQuestion == null || securityQuestion.isEmpty() ||
            securityAnswer == null || securityAnswer.isEmpty()) {

            request.setAttribute("errorMessage", "All fields are required");
            request.setAttribute("user", currentUser);
            RequestDispatcher dispatcher = request.getRequestDispatcher("updateprofile.jsp?id=" + id);
            dispatcher.forward(request, response);
            return;
        }

        // Validate phone number format
        if (!phone.matches("\\d{10}")) {
            request.setAttribute("errorMessage", "Phone number must be 10 digits");
            request.setAttribute("user", currentUser);
            RequestDispatcher dispatcher = request.getRequestDispatcher("updateprofile.jsp?id=" + id);
            dispatcher.forward(request, response);
            return;
        }

        // Update profile with security questions
        boolean isTrue = UserService.updateProfile(
            id,
            name,
            gmail,
            password,
            phone,
            securityQuestion,
            securityAnswer
        );

        if (isTrue) {
            // Update session with new user data
            UserModel updatedUser = UserService.getUserById(id);
            request.getSession().setAttribute("user", updatedUser);

            // Show success message
            String alertMessage = "Profile Updated Successfully!";
            response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='profile.jsp';</script>");
        } else {
            request.setAttribute("errorMessage", "Failed to update profile. Please try again.");
            request.setAttribute("user", currentUser);
            RequestDispatcher dispatcher = request.getRequestDispatcher("updateprofile.jsp?id=" + id);
            dispatcher.forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Handle GET requests (show the edit form)
            String id = request.getParameter("id");
            if (id == null || id.isEmpty()) {
                response.sendRedirect("login.jsp?error=Invalid user ID");
                 return;
            }

            UserModel userDetails = UserService.getUserById(id);
            if (userDetails == null) {
                response.sendRedirect("login.jsp?error=User not found");
                 return;
            }

            request.setAttribute("user", userDetails);
            RequestDispatcher dispatcher = request.getRequestDispatcher("updateprofile.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace(); // Log the exception (for debugging)
            response.sendRedirect("login.jsp?error=An error occurred while processing your request");
        }
    }

}