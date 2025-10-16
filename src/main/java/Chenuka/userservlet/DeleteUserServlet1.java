package Chenuka.userservlet;

import javax.servlet.*;
import javax.servlet.http.*;

import Chenuka.service.UserService;

import javax.servlet.annotation.*;
import java.io.IOException;

@SuppressWarnings("serial")
@WebServlet("/DeleteUserServlet1")
public class DeleteUserServlet1 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String id = request.getParameter("id");
            boolean isDeleted = false;
             isDeleted = UserService.deleteData(id);

            if (isDeleted) {
                response.sendRedirect("GetAllUsersServlet");
            }  else {
                 response.getWriter().println("<script>alert('Failed to delete user!');window.location.href='GetAllUsersServlet';</script>");
            }
        } catch (IOException e) {
            throw e; // Rethrow to let the container handle it
        } catch (Exception e) {
            e.printStackTrace();
             response.getWriter().println("<script>alert('An error occurred while deleting user.');window.location.href='GetAllUsersServlet';</script>");
        }
    }
}