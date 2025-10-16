package Chenuka.userservlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/profileServlet")
public class profileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		processRequest(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		processRequest(request, response);
	}
	private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    try {
	        Chenuka.usermodel.UserModel user = (Chenuka.usermodel.UserModel) request.getSession().getAttribute("user");
	        if (user != null) {
	            request.setAttribute("user", user);
	             request.getRequestDispatcher("profile.jsp").forward(request, response);
	        } else {
	            response.sendRedirect("login.jsp");
	        }
	    } catch (ServletException | IOException e) {
	        e.printStackTrace();
	         throw e; // Rethrow to let the container handle it or log as needed
	    } catch (Exception e) {
	        e.printStackTrace();
	         response.sendRedirect("login.jsp?error=Unexpected error occurred");
	    }
	}


}
