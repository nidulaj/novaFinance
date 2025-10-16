package Chenuka.userservlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/UserInsertServlet")
public class UserInsertServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");

        // Get all form parameters including security fields
        String name = request.getParameter("name");
        String gmail = request.getParameter("gmail");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String securityQuestion = request.getParameter("securityQuestion");
        String securityAnswer = request.getParameter("securityAnswer");

        // Validate required fields
        if (name == null || name.isEmpty() ||
            gmail == null || gmail.isEmpty() ||
            password == null || password.isEmpty() ||
            phone == null || phone.isEmpty() ||
            securityQuestion == null || securityQuestion.isEmpty() ||
            securityAnswer == null || securityAnswer.isEmpty()) {
            
            response.getWriter().println("<script>alert('All fields are required!');window.history.back();</script>");
            return;
        }
        try {
            // Validate phone number format (10 digits)
            if (!phone.matches("\\d{10}")) {
                response.getWriter().println("<script>alert('Phone number must be 10 digits!');window.history.back();</script>");
                 return;
            }

            // Check if email already exists
            if (Chenuka.service.UserService.isEmailExists(gmail)) {
                response.getWriter().println("<script>alert('Email already registered!');window.history.back();</script>");
                 return;
            }

            // Insert data with security questions
            boolean isInserted = Chenuka.service.UserService.insertData(
                name, 
                gmail, 
                password, 
                phone,
                securityQuestion,
                securityAnswer
            );

            if (isInserted) {
                response.getWriter().println("<script>alert('Registration Successful!');window.location.href='login.jsp';</script>");
            } else {
                response.getWriter().println("<script>alert('Failed to register. Please try again.');window.history.back();</script>");
            }
        } catch (IOException e) {
            e.printStackTrace();
             response.getWriter().println("<script>alert('I/O Error occurred. Please try again later.');window.history.back();</script>");
        } catch (Exception e) {
            e.printStackTrace();
             response.getWriter().println("<script>alert('Unexpected error occurred.');window.history.back();</script>");
        }
    }
}