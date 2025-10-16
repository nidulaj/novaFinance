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
import nidula.model.transactionModel;
import nidula.service.accountController;
import nidula.service.transactionController;


/**
 * Servlet implementation class scheduledDeleteServlet
 */
@WebServlet("/accountDeleteServlet")
public class accountDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int accNum = Integer.parseInt(request.getParameter("accNum"));
		boolean isTrue;
		isTrue = accountController.deleteData(accNum);
		
		if(isTrue == true) {
			String alertMessage = "Data delete successfully";
			response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='allAccounts.jsp';</script>");

		}
		else {
			List<accountModel> accountDetails = accountController.getById(accNum);
			request.setAttribute("accountDetails", accountDetails);
			
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}

	}
}
