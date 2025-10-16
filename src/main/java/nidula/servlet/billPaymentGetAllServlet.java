package nidula.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import nidula.model.billPaymentModel;
import nidula.service.billPaymentController;

/**
 * Servlet implementation class billPaymentGetAllServlet
 */
@WebServlet("/billPaymentGetAllServlet")
public class billPaymentGetAllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List <billPaymentModel> allBillPayments = billPaymentController.getAllData();
		request.setAttribute("allBillPayments", allBillPayments);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("accountHistory.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
