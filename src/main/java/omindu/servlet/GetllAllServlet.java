package omindu.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import omindu.model.LoanModel;
import omindu.service.LoanController;

@WebServlet("/GetllAllServlet")
public class GetllAllServlet extends HttpServlet {
private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List <LoanModel> allLoans = LoanController.	getAllLoans();
		request.setAttribute("allLoans", allLoans);	
	
		RequestDispatcher dispatcher = request.getRequestDispatcher("Adminpage.jsp");
		dispatcher.forward(request, response);
	
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request,response);
	}

}
