package dewduni.con_servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class GetAllServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Fetch the list of inquiries using the con_service (now for inquiries)
        List<dewduni.con_model.con_Model> inquiries = dewduni.con_service.con_service.getAllInquiries(); // Change method if needed

        // Set the inquiries list as an attribute in the request
        request.setAttribute("inquiries", inquiries); // Updated to 'inquiries'

        // Forward the request to the Display.jsp page
        RequestDispatcher dispatcher = request.getRequestDispatcher("Display.jsp");
        dispatcher.forward(request, response);
    }
}
