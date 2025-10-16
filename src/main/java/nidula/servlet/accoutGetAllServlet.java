package nidula.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import nidula.model.accountModel;
import nidula.service.accountController;

/**
 * Servlet implementation class accoutGetAllServlet
 */
@WebServlet("/accoutGetAllServlet")
public class accoutGetAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List <accountModel> allAccounts = accountController.getAllAccount();
		request.setAttribute("allAccounts", allAccounts);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("allAccounts.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
