package nidula.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import nidula.model.transactionModel;
import nidula.service.transactionController;

/**
 * Servlet implementation class transactionGetAllServlet
 */
@WebServlet("/transactionGetAllServlet")
public class transactionGetAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List <transactionModel> allTransactions = transactionController.getAllData();
		request.setAttribute("allTransactions", allTransactions);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("accountHistory.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
