package nidula.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import nidula.service.transactionController;

/**
 * Servlet implementation class transactionInsertServlet
 */
@WebServlet("/transactionInsertServlet")
public class transactionInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int transactionAccNum = Integer.parseInt(request.getParameter("transactionAccount"));
		int beneficiaryAccNum = Integer.parseInt(request.getParameter("accountNumber"));
		String beneficiaryName = request.getParameter("accountHolder");
		String type = request.getParameter("transactionType");
		String date = request.getParameter("date");
		double amount = Double.parseDouble(request.getParameter("amount"));
		String description = request.getParameter("description");
		
		boolean isTrue = false;
		try {
			transactionController.validateSuffientBalance(amount,transactionAccNum);
			transactionController.validateBeneficiaryAccNum(beneficiaryAccNum);
			isTrue = transactionController.insertData(transactionAccNum, beneficiaryAccNum, beneficiaryName, type, date, amount, description);
			
			if(isTrue == true) {
				String alertMessage = "Data insert successfully";
				response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='home.jsp';</script>");
			}
			else {
				RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
				dis2.forward(request, response);
			}
		} catch (InsufficientFundsException | AccountNotFoundException e) {
			request.setAttribute("error", e.getMessage());
	        request.getRequestDispatcher("exceptionError.jsp").forward(request, response);
		}
		
		
		
	}

}
