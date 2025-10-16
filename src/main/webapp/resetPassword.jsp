<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>
    <meta charset="UTF-8">
    <title>Reset Password</title>
    <link rel="stylesheet" href="css/resetpassword.css">
</head>
<body>
    <div class="container">
        <h2>Reset Password</h2>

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

<form action="./ResetPasswordServlet" method="post" onsubmit="return validatePassword()">
    <%-- Add hidden field for token --%>
    <input type="hidden" name="token" value="<%= request.getParameter("token") != null ? request.getParameter("token") : "" %>">

    <div class="form-group">
        <label for="newPassword">New Password:</label>
        <input type="password" id="newPassword" name="newPassword" required>
        <span class="password-toggle" onclick="togglePassword('newPassword')">Show</span>
        <div class="password-hint">Minimum 8 characters with at least 1 number and 1 special character (!@#$%^*)</div>
        <div id="newPasswordError" class="error-message"></div>
    </div>

    <div class="form-group">
        <label for="confirmPassword">Confirm Password:</label>
        <input type="password" id="confirmPassword" name="confirmPassword" required>
        <span class="password-toggle" onclick="togglePassword('confirmPassword')">Show</span>
        <div id="confirmPasswordError" class="error-message"></div>
    </div>

    <div class="form-group">
        <input type="submit" value="Reset Password">
    </div>
</form>

    
    <script src="script/rpass.js"></script>
   
</div>
</body>
</html>