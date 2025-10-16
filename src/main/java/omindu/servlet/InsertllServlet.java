package omindu.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import omindu.service.LoanController;


@WebServlet("/insertllServlet")
public class InsertllServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fullName = request.getParameter("fullName");
		String accountNumber = request.getParameter("accountNumber");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String loanType = request.getParameter("loanType");
		String loanAmount = request.getParameter("loanAmount");
		String loanTerm = request.getParameter("loanTerm");
		String purpose = request.getParameter("purpose");
		String employmentStatus = request.getParameter("employmentStatus");
		String income = request.getParameter("income");
		
		boolean isTrue;
		isTrue = LoanController.insertData(fullName, accountNumber, email, phone, loanType,loanAmount,loanTerm,purpose,employmentStatus,income);
		
		if(isTrue == true) {
			String alertMessage = "Data insert successfully";
			response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='home.jsp'</script>");

			
		}
		else {
			RequestDispatcher dis2 = request.getRequestDispatcher("Wrong.jsp");
			dis2.forward(request, response);
		}
	}

}