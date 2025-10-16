<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Security Question</title>
    <link rel="stylesheet" href="css/se_answer.css">
</head>
<body>
    <div class="container">
        
        <h2>Security Verification</h2>
        
        <%-- Display error message if present --%>
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert alert-danger">
                <%= request.getAttribute("errorMessage") %>
            </div>
        <% } %>
        
        <div class="security-question">
            <p><strong>Your Security Question:</strong><br>${securityQuestion}</p>
        </div>
        
        <form action="./SecurityAnswerServlet" method="post">
            <div class="form-group">
                <label for="securityAnswer">Your Answer:</label>
                <input type="text" id="securityAnswer" name="securityAnswer" required
                       maxlength="100" pattern="[A-Za-z0-9 ]+" 
                       title="Only letters, numbers, and spaces are allowed">
            </div>
            
            <div class="form-group">
                <input type="submit" value="Verify Identity">
            </div>
        </form>
    </div>
</body>
</html>