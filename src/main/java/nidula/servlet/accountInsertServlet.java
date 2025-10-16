package nidula.servlet;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import nidula.service.accountController;

@WebServlet("/accountInsertServlet")
public class accountInsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false); // don't create new session
	    if (session == null || session.getAttribute("id") == null) {
	        response.sendRedirect("login.jsp");
	        return;
	    }

	    int userId = (Integer) session.getAttribute("id");

	    boolean isTrue = accountController.insertAccount(userId);

	    if (isTrue) {
	        String alertMessage = "Data inserted successfully";
	        response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='accountSummary.jsp';</script>");
	    } else {
	        RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
	        dis2.forward(request, response);
	    }
	}
}
