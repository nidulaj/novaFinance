package dewduni.con_servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Retrieve the inquiry ID from the request
            String inquiryIdStr = request.getParameter("id");

            if (inquiryIdStr != null && !inquiryIdStr.isEmpty()) {
                // Convert inquiry ID to integer
                int inquiryId = Integer.parseInt(inquiryIdStr);

                // Attempt to delete the inquiry
                boolean isDeleted = dewduni.con_service.con_service.deleteData(inquiryId);

                if (isDeleted) {
                    // Inquiry successfully deleted, redirect to Display.jsp
                    request.setAttribute("message", "Inquiry deleted successfully!");
                    request.getRequestDispatcher("Display.jsp").forward(request, response);
                } else {
                    // Failed to delete the inquiry
                    request.setAttribute("error", "Failed to delete the inquiry. Please try again.");
                    request.getRequestDispatcher("Display.jsp").forward(request, response);
                }
            } else {
                // Invalid ID, redirect back with error message
                request.setAttribute("error", "Invalid inquiry ID.");
                request.getRequestDispatcher("Display.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            // Handle the case where the ID is not a valid integer
            request.setAttribute("error", "Invalid inquiry ID format.");
            request.getRequestDispatcher("Display.jsp").forward(request, response);
        } catch (Exception e) {
            // General error handling
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while deleting the inquiry.");
            request.getRequestDispatcher("Display.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Optionally, redirect GET requests to the doPost method
        doPost(request, response);
    }
}
