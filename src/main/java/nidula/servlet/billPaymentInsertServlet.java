package nidula.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import nidula.service.billPaymentController;

/**
 * Servlet implementation class billPaymentInsertServlet
 */
@WebServlet("/billPaymentInsertServlet")
public class billPaymentInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int transactionAccNum = Integer.parseInt(request.getParameter("transactionAccount"));
		String billType = request.getParameter("billType");
		int billNumber = Integer.parseInt(request.getParameter("billNumber"));
		double amount = Double.parseDouble(request.getParameter("amount"));
		
		boolean isTrue;
		isTrue = billPaymentController.insertData(transactionAccNum, billType, billNumber,amount);
		
		if(isTrue == true) {
			String alertMessage = "Data insert successfully";
			response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='home.jsp';</script>");
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}
	}

}
