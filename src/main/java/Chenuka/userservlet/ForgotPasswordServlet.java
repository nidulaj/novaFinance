package Chenuka.userservlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Chenuka.service.UserService;

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        HttpSession session = request.getSession();
        
        // Validate email
        if (email == null || email.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Email is required");
            request.getRequestDispatcher("forgotPassword.jsp").forward(request, response);
            return;
        }
        
        if (!isValidEmail(email)) {
            request.setAttribute("errorMessage", "Please enter a valid email address");
            request.setAttribute("email", email);
            request.getRequestDispatcher("forgotPassword.jsp").forward(request, response);
            return;
        }
        
        try {
            // Check if email exists in database
            boolean emailExists = UserService.isEmailExists(email);
            
            if (emailExists) {
                // Get security question for the user
                String securityQuestion = UserService.getSecurityQuestion(email);
                
                if (securityQuestion == null || securityQuestion.isEmpty()) {
                    request.setAttribute("errorMessage", "No security question set for this account");
                    request.getRequestDispatcher("forgotPassword.jsp").forward(request, response);
                    return;
                }
                
                // Store email and question in session for verification
                session.setAttribute("email", email);
                session.setAttribute("securityQuestion", securityQuestion);
                
                // Redirect to security question page
                request.setAttribute("securityQuestion", securityQuestion);
                request.getRequestDispatcher("securityAnswer.jsp").forward(request, response);
            } else {
                // For security, don't reveal if email exists or not
                request.setAttribute("successMessage", "If an account exists for this email, you will receive further instructions.");
                request.getRequestDispatcher("forgotPassword.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred. Please try again later.");
            request.getRequestDispatcher("forgotPassword.jsp").forward(request, response);
        }
    }
    
    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email != null && email.matches(emailRegex);
    }
}