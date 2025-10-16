<%@ page import="java.util.* " %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="dewduni.con_service.con_service" %>
<%@ page import="dewduni.con_model.con_Model" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inquiry Management</title>
    <link rel="stylesheet" type="text/css" href="./css/display.css">
    
</head>
<body>
<a href="Adminpage.jsp"><button class="return-btn">Return to Admin Dashboard</button></a>
    <h1>Inquiry Management</h1><div class="search-box"></div>
    <div class="search-container">
        <input type="text" id="searchInput" placeholder="Search inquiries...">
    </div>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Full Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Account</th>
                <th>Subject</th>
                <th>Message</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <%
            List<con_Model> inquiries = con_service.getAllInquiries();
            if (inquiries != null) {
                for (con_Model inquiry : inquiries) {
            %>
                <tr>
                    <td><%= inquiry.getInquiryId() %></td>
                    <td><%= inquiry.getFullName() %></td>
                    <td><%= inquiry.getEmail() %></td>
                    <td><%= inquiry.getPhoneNumber() %></td>
                    <td><%= inquiry.getAccountNumber() %></td>
                    <td><%= inquiry.getSubject() %></td>
                    <td><%= inquiry.getMessage() %></td>
                    <td>
                        <div class="action-buttons">
                            <a href="UpdateServlet?id=<%= inquiry.getInquiryId() %>" class="btn-update">
                                Update
                            </a>
                            <form action="DeleteServlet" method="post" onsubmit="return confirm('Are you sure you want to delete this inquiry?');" class="btn-delete">
                                <input type="hidden" name="id" value="<%= inquiry.getInquiryId() %>">
                                <button type="submit">Delete</button>
                            </form>
                        </div>
                    </td>
                </tr>
            <%
                }
            } else {
            %>
                <tr>
                    <td colspan="8" style="text-align: center;">No inquiries found</td>
                </tr>
            <%
            }
            %>
        </tbody>
    </table>
    <script src="script/display.js"></script>
</body>
</html>