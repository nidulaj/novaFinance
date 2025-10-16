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
 * Servlet implementation class scheduledUpdateServlet
 */
@WebServlet("/scheduledUpdateServlet")
public class scheduledUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int referenceNumber = Integer.parseInt(request.getParameter("referenceNumber"));
		int beneficiaryAccNum = Integer.parseInt(request.getParameter("accountNumber"));
		String beneficiaryName = request.getParameter("accountHolder");
		String type = request.getParameter("transactionType");
		String date = request.getParameter("date");
		double amount = Double.parseDouble(request.getParameter("amount"));
		String description = request.getParameter("description");
		
		boolean isTrue;
		isTrue = transactionController.updatedata(referenceNumber, beneficiaryAccNum, beneficiaryName, type, date, amount, description);
		
		if(isTrue == true) {
			List<transactionModel> scheduledTransactionDetails = transactionController.getById(referenceNumber);
			request.setAttribute("scheduledTransactionDetails", scheduledTransactionDetails);
			String alertMessage = "Data updated successfully";
			response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='scheduledTransactions.jsp';</script>");

		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}
	}

}
