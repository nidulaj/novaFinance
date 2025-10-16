package Chenuka.userservlet;

import javax.servlet.*;
import javax.servlet.http.*;

import Chenuka.service.UserService;
import Chenuka.usermodel.UserModel;

import javax.servlet.annotation.*;
import java.io.IOException;

@SuppressWarnings("serial")
@WebServlet("/EditUserServlet")
public class EditUserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String id = request.getParameter("id");
            
            if (id == null || id.isEmpty()) {
                request.setAttribute("errorMessage", "Invalid user ID");
                response.sendRedirect("GetAllUsersServlet");
                 return;
            }
            
            UserModel user = UserService.getUserById(id);
            
            if (user == null) {
                request.setAttribute("errorMessage", "User not found");
                response.sendRedirect("GetAllUsersServlet");
                 return;
            }
            
            request.setAttribute("user", user);
            RequestDispatcher dispatcher = request.getRequestDispatcher("editUser.jsp");
            dispatcher.forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred: " + e.getMessage());
            response.sendRedirect("GetAllUsersServlet");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = request.getParameter("id");
        if (id == null || id.isEmpty()) {
            request.setAttribute("errorMessage", "Invalid user ID");
            response.sendRedirect("GetAllUsersServlet");
             return;
        }

        try {
            // Get all form parameters
            String name = request.getParameter("name");
            String email = request.getParameter("email"); 
            String password = request.getParameter("password");
            String phone = request.getParameter("phone");
            String securityQuestion = request.getParameter("security_question");
            String securityAnswer = request.getParameter("security_answer");

            // Validate required fields
            if (name == null || name.isEmpty() ||
                email == null || email.isEmpty() ||
                password == null || password.isEmpty() ||
                phone == null || phone.isEmpty() ||
                securityQuestion == null || securityQuestion.isEmpty() ||
                securityAnswer == null || securityAnswer.isEmpty()) {
                
                request.setAttribute("errorMessage", "All fields are required");
                response.sendRedirect("EditUserServlet?id=" + id);
                return;
            }

            // Call the controller method to update user
            boolean isUpdated = UserService.updateProfile(
                id, name, email, password, phone, 
                securityQuestion, securityAnswer
            );

            if (isUpdated) {
                request.setAttribute("successMessage", "User updated successfully");
                 response.sendRedirect("GetAllUsersServlet");
            } else {
                request.setAttribute("errorMessage", "Update failed. Please try again.");
                 response.sendRedirect("EditUserServlet?id=" + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred: " + e.getMessage());
             response.sendRedirect("EditUserServlet?id=" + id);
        }
    }
}