package nidula.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import nidula.model.accountModel;
import nidula.service.accountController;

@WebServlet("/bankAccountGetAllServlet")
public class bankAccountGetAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false); // Use existing session
	    if (session == null || session.getAttribute("id") == null) {
	        response.sendRedirect("login.jsp"); // Redirect if user is not logged in
	        return;
	    }

	    int userId = (Integer) session.getAttribute("id"); // Get userId from session

	    // Now fetch user-specific accounts
	    List<accountModel> allAccounts = accountController.getAllAccountByUserID(userId);
	    request.setAttribute("allAccounts", allAccounts);

	    RequestDispatcher dispatcher = request.getRequestDispatcher("accountSummary.jsp");
	    dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    doGet(request, response);
	}
}
