package Chenuka.userservlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Chenuka.service.UserService;
import Chenuka.usermodel.UserModel;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String gmail = request.getParameter("gmail");
        String password = request.getParameter("password");
        
        try {
            // Validate input first
            if (gmail == null || gmail.trim().isEmpty() || password == null || password.trim().isEmpty()) {
                throw new LoginValidationException("Email and password are required");
            }
            
            // Check if account is locked
            if (Chenuka.service.UserService.LoginAttemptService.isAccountLocked(gmail)) {
                sendAlert(response, "Account locked due to too many failed attempts. Please try again later.", "login.jsp");
                return;
            }
            
            List<UserModel> userlogin = UserService.loginValidate(gmail, password);
            //business logic
            if (userlogin.isEmpty()) {
                Chenuka.service.UserService.LoginAttemptService.loginFailed(gmail);
               int remainingAttempts = Chenuka.service.UserService.LoginAttemptService.getRemainingAttempts(gmail);
               sendAlert(response, "Invalid email address. Remaining attempts: " + remainingAttempts, "login.jsp");
                return;
            }
            
            UserModel user = userlogin.get(0);
            //case insesitive
            if (user.validatePassword(password)) {
                Chenuka.service.UserService.LoginAttemptService.loginSucceeded(gmail);
                request.getSession().setAttribute("user", user);
                request.getSession().setAttribute("name", user.getName());
                request.getSession().setAttribute("id", user.getId());
                 response.sendRedirect("home.jsp");
            } else {
                Chenuka.service.UserService.LoginAttemptService.loginFailed(gmail);
                 int remainingAttempts = Chenuka.service.UserService.LoginAttemptService.getRemainingAttempts(gmail);
                if (remainingAttempts <= 0) {
                    sendAlert(response, "Account locked due to too many failed attempts. Please try again later.", "login.jsp");
                } else {
                    sendAlert(response, "Invalid password. Remaining attempts: " + remainingAttempts, "login.jsp");
                }
            }
            
        } catch (LoginValidationException e) {
            sendAlert(response, e.getMessage(), "login.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
    
    private void sendAlert(HttpServletResponse response, String message, String redirectPage) 
            throws IOException {
        String script = String.format(
            "<script>alert('%s'); window.location.href='%s';</script>",
            message.replace("'", "\\'"), 
            redirectPage
        );
        response.setContentType("text/html");
        response.getWriter().println(script);
    }
}