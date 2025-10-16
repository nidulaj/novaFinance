package Chenuka.userservlet;

import javax.servlet.*;
import javax.servlet.http.*;

import Chenuka.service.UserService;
import Chenuka.usermodel.UserModel;

import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@SuppressWarnings("serial")
@WebServlet("/GetAllUsersServlet")
public class GetAllUsersServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String searchKeyword = request.getParameter("search");
        List<UserModel> userList;
        
        if (searchKeyword != null && !searchKeyword.isEmpty()) {
            userList = UserService.searchUsers(searchKeyword);
        } else {
            userList = UserService.getAllUsers(); // Load all users if no search
        }
        
        request.setAttribute("userList", userList);
        request.getRequestDispatcher("regdisplay.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            doGet(request, response);
        } catch (ServletException | IOException e) {
            e.printStackTrace(); 
            throw e; // Rethrow to let the container handle it or log it upstream
        }
    }

}