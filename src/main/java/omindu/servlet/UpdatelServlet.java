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

@WebServlet("/UpdatelServlet")
public class UpdatelServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Block GET requests explicitly
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported.");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String applicationId = request.getParameter("Application_id");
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

        boolean isUpdated = false;

        try {
            isUpdated = LoanController.updateData(applicationId, fullName, accountNumber, email, phone, 
                loanType, loanAmount, loanTerm, purpose, employmentStatus, income);
        } catch (Exception e) {
            e.printStackTrace();
            // Optionally, set an error message to show in the JSP
            request.setAttribute("errorMessage", "Update failed due to an internal error.");
        }

        if (isUpdated) {
            List<LoanModel> loanDetails = LoanController.getById(applicationId);
            request.setAttribute("loanDetails", loanDetails);

            // Forward to GetAllServlet (server-side forward)
            RequestDispatcher dispatcher = request.getRequestDispatcher("GetllAllServlet");
            dispatcher.forward(request, response);
        } else {
            // Forward to Wrong.jsp on failure
            RequestDispatcher dispatcher2 = request.getRequestDispatcher("Wrong.jsp");
            dispatcher2.forward(request, response);
        }
    }
}
