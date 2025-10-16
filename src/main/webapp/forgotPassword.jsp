<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Forgot Password</title>
    <link rel="stylesheet" href="css/forgotPassword.css">
</head>
<body>
    <div class="container">
        
        <h2>Forgot Password</h2>
        
        <%-- Display error message if present --%>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert alert-danger">
                <%= request.getAttribute("errorMessage") %>
            </div>
        <% } %>
        
        <%-- Display success message if present --%>
        <% if (request.getAttribute("successMessage") != null) { %>
            <div class="alert alert-success">
                <%= request.getAttribute("successMessage") %>
            </div>
        <% } %>
        
        <form action="./ForgotPasswordServlet" method="post">
            <div class="form-group">
                <label for="email">Enter your email:</label>
                <input type="email" id="email" name="email" required 
                       value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>">
            </div>
            <div class="form-group">
                <input type="submit" value="Continue">
            </div>
        </form>
        
        <div class="login-link">
            Remember your password? <a href="login.jsp">Login here</a>
        </div>
    </div>
</body>
</html>