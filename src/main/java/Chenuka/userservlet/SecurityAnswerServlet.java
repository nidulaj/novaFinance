package Chenuka.userservlet;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Chenuka.usermodel.Verifiable;

@WebServlet("/SecurityAnswerServlet")
public class SecurityAnswerServlet extends HttpServlet implements Verifiable {
    private String securityAnswer;
 // Method to validate security answer (implements Verifiable interface)-Case-insensitive,drop space
    @Override
    public boolean verifySecurityAnswer(String inputAnswer) {
        return this.securityAnswer != null && 
               this.securityAnswer.equalsIgnoreCase(inputAnswer.trim());
    }

    private static final long serialVersionUID = 1L;
    private static final Logger logger = Logger.getLogger(SecurityAnswerServlet.class.getName());

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null) {
            handleInvalidSession(request, response);
            return;
        }
        
        String submittedAnswer = request.getParameter("securityAnswer");
        String email = (String) session.getAttribute("email");
        
        // Validate session and input
        if (email == null || email.isEmpty()) {
            handleInvalidSession(request, response);
            return;
        }
        
        if (submittedAnswer == null || submittedAnswer.trim().isEmpty()) {
            setErrorAndForward(request, response, "Please provide an answer to the security question", email);
            return;
        }
        
        submittedAnswer = submittedAnswer.trim();
        
        try {
            // Verify security answer
            boolean isAnswerCorrect = Chenuka.service.UserService.validateSecurityAnswer(email, submittedAnswer);
            
            if (isAnswerCorrect) {
                // Mark security verification as complete in session
                 session.setAttribute("securityVerified", true);
                
                // Generate and store reset token (in a real app, store in DB with expiration)
                String resetToken = java.util.UUID.randomUUID().toString();
                 session.setAttribute("resetToken", resetToken);
                
                // Redirect to password reset page with token
                response.sendRedirect("resetPassword.jsp?token=" + resetToken);
            } else {
                logger.log(Level.INFO, "Incorrect security answer attempt for email: {0}", email);
                 setErrorAndForward(request, response, "Incorrect answer. Please try again.", email);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error verifying security answer", e);
             setErrorAndForward(request, response, "A system error occurred. Please try again later.", email);
        }
    }

    private void handleInvalidSession(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setAttribute("errorMessage", "Session expired or invalid. Please start the process again.");
        request.getRequestDispatcher("forgotPassword.jsp").forward(request, response);
    }
    
    private void setErrorAndForward(HttpServletRequest request, HttpServletResponse response, 
            String errorMessage, String email) throws ServletException, IOException {
        request.setAttribute("errorMessage", errorMessage);
        request.setAttribute("email", email);
        request.setAttribute("securityQuestion", request.getSession().getAttribute("securityQuestion"));
        request.getRequestDispatcher("securityQuestion.jsp").forward(request, response);
    }
}