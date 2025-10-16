package dewduni.con_servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dewduni.con_service.con_service;

@WebServlet("/InsertServlet")
public class InsertServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set response content type
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            // Retrieve and validate parameters
            String fullName = validateParameter(request.getParameter("name"), "Name");
            String email = validateParameter(request.getParameter("email"), "Email");
            String phoneNumber = request.getParameter("phone"); // Optional
            String accountNumber = request.getParameter("account"); // Optional
            String subject = validateParameter(request.getParameter("subject"), "Subject");
            String message = validateParameter(request.getParameter("message"), "Message");

            // Insert data using the service layer
            boolean isInserted = con_service.insertData(fullName, email, phoneNumber, 
                                     accountNumber, subject, message);

            if (isInserted) {
                // Success - show alert and redirect
                out.println("<script type='text/javascript'>");
                out.println("alert('Inquiry Submitted Successfully!');");
                out.println("window.location.href='home.jsp';");
                out.println("</script>");
            } else {
                // Insertion failed
                request.setAttribute("errorMessage", "Failed to submit inquiry. Please try again.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
                dispatcher.forward(request, response);
            }
        } catch (Exception e) {
            // Handle any exceptions
            request.setAttribute("errorMessage", "An error occurred: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
            dispatcher.forward(request, response);
        } finally {
            out.close();
        }
    }
    
    private String validateParameter(String param, String fieldName) throws Exception {
        if (param == null || param.trim().isEmpty()) {
            throw new Exception(fieldName + " is required");
        }
        return param.trim();
    }
}