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

@WebServlet("/DeletelServlet")
public class DeletelServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // You don't need doGet if it's empty — but I'll leave it here fixed.
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("GetllAllServlet"); // Redirect if someone tries GET
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String applicationId = request.getParameter("id");  // Fix parameter name. In your JSP form, it's name="id"
        boolean isTrue = LoanController.deleteData(applicationId);

        if (isTrue) {
            String alertMessage = "Data deleted successfully!";
            response.getWriter().println("<script>alert('" + alertMessage + "');window.location.href='GetllAllServlet';</script>");
        } else {
            List<LoanModel> loanDetails = LoanController.getById(applicationId);
            request.setAttribute("loanDetails", loanDetails);
            RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
            dispatcher.forward(request, response);
        }
    }
}
