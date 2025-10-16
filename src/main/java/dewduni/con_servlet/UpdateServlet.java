package dewduni.con_servlet;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dewduni.con_model.con_Model;
import dewduni.con_service.con_service;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handle POST request for updating inquiry details
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Retrieve updated inquiry details from the request
            String idStr = request.getParameter("id");
            String fullName = request.getParameter("name");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phone");
            String accountNumber = request.getParameter("account");
            String subject = request.getParameter("subject");
            String message = request.getParameter("message");

            // Validate and ensure id is properly parsed
            if (idStr != null && !idStr.isEmpty()) {
                int id = Integer.parseInt(idStr); // Convert to integer

                // Pass the updated details and ID to the service layer to update the database
                boolean isUpdated = con_service.updateData(id, fullName, email, phoneNumber, accountNumber, subject, message);

                if (isUpdated) {
                    // If update is successful, fetch the updated details to confirm
                    con_Model inquiryDetails = con_service.getById(id);
                    request.setAttribute("inquiryDetails", inquiryDetails);

                    // Display success message and redirect to the appropriate page
                    request.setAttribute("message", "Inquiry Updated Successfully!");
                    RequestDispatcher dispatcher = request.getRequestDispatcher("Display.jsp");
                    dispatcher.forward(request, response); // Forward to Display.jsp

                } else {
                    // If update fails, forward to an error page with a message
                    request.setAttribute("error", "Failed to update inquiry. Please try again.");
                    RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
                    dispatcher.forward(request, response);
                }
            } else {
                // If ID is not valid, redirect back to the form or error page
                request.setAttribute("error", "Invalid Inquiry ID.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
                dispatcher.forward(request, response);
            }
        } catch (NumberFormatException e) {
            // Handle cases where ID is not a valid integer
            request.setAttribute("error", "Invalid Inquiry ID format.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            // General error handling
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while updating the inquiry.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
            dispatcher.forward(request, response);
        }
    }

    // Handle GET request to show the form for updating inquiry details
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Retrieve the inquiry ID from the request
            String idStr = request.getParameter("id");
            
            if (idStr != null && !idStr.isEmpty()) {
                int id = Integer.parseInt(idStr);
                
                // Fetch the inquiry details using the ID
                con_Model inquiryDetails = con_service.getById(id);

                if (inquiryDetails != null) {
                    // Set inquiry details as a request attribute for displaying in the edit form
                    request.setAttribute("inquiryDetails", inquiryDetails);

                    // Forward to the page where the user can edit the inquiry details
                    RequestDispatcher dispatcher = request.getRequestDispatcher("editInquiry.jsp");
                    dispatcher.forward(request, response);
                } else {
                    request.setAttribute("error", "Inquiry not found with ID: " + id);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
                    dispatcher.forward(request, response);
                }
            } else {
                request.setAttribute("error", "Invalid Inquiry ID.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
                dispatcher.forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid Inquiry ID format.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            // Handle errors while fetching inquiry details
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while fetching inquiry details.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
            dispatcher.forward(request, response);
        }
    }
}