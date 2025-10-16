package Chenuka.userservlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Chenuka.service.UserService;

@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null) {
            request.setAttribute("errorMessage", "Session expired. Please start the password reset process again.");
            request.getRequestDispatcher("forgotPassword.jsp").forward(request, response);
             return;
        }
        
        String token = request.getParameter("token");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");
        String sessionToken = (String) session.getAttribute("resetToken");
        String email = (String) session.getAttribute("email");
        
        // Validate token
        if (token == null || !token.equals(sessionToken)) {
            request.setAttribute("errorMessage", "Invalid password reset link");
            request.getRequestDispatcher("resetPassword.jsp").forward(request, response);
             return;
        }
        
        // Validate passwords
        if (newPassword == null || newPassword.trim().isEmpty() || 
            confirmPassword == null || confirmPassword.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Both password fields are required");
            request.getRequestDispatcher("resetPassword.jsp").forward(request, response);
             return;
        }
        
        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "Passwords do not match");
            request.getRequestDispatcher("resetPassword.jsp").forward(request, response);
            return;
        }
        
        // Basic password length check (minimum 8 characters)
        if (newPassword.length() < 8) {
            request.setAttribute("errorMessage", 
                "Password must be at least 8 characters long");
            request.getRequestDispatcher("resetPassword.jsp").forward(request, response);
            return;
        }
        
        try {
            // Update password in database
            boolean isUpdated = UserService.updatePassword(email, newPassword);
            
            if (isUpdated) {
                // Invalidate session attributes
                session.removeAttribute("resetToken");
                session.removeAttribute("securityVerified");
                session.removeAttribute("email");
                
                request.setAttribute("successMessage", "Password has been reset successfully. Please login with your new password.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Failed to update password. Please try again.");
                request.getRequestDispatcher("resetPassword.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred while resetting your password. Please try again.");
            request.getRequestDispatcher("resetPassword.jsp").forward(request, response);
        }
    }
}