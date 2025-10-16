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
 * Servlet implementation class scheduledDeleteServlet
 */
@WebServlet("/scheduledDeleteServlet")
public class scheduledDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int referenceNum = Integer.parseInt(request.getParameter("refNum"));
		boolean isTrue;
		isTrue = transactionController.deleteData(referenceNum);
		
		if(isTrue == true) {
			String alertMessage = "Data delete successfully";
			response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='scheduledTransactions.jsp';</script>");

		}
		else {
			List<transactionModel> scheduledTransactionDetails = transactionController.getById(referenceNum);
			request.setAttribute("scheduledTransactionDetails", scheduledTransactionDetails);
			
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}

	}
}
