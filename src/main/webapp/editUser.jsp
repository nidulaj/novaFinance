<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit User</title>
    <link rel="stylesheet" href="css/editUser.css">
</head>
<body>
    <h1>Edit User</h1>
    
    <c:if test="${not empty requestScope.errorMessage}">
        <div class="error-message" style="color: red; margin: 15px 0; padding: 10px; background-color: #ffeeee;">
            <c:out value="${requestScope.errorMessage}"/>
        </div>
    </c:if>
    
    <form action="./EditUserServlet" method="post">
        <input type="hidden" name="id" value="${user.id}">
        
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" value="${user.name}" required>
        
        <label for="email">Email:</label>
        <input type="email" id="email" name="email" value="${user.email}" required>
        
        <label for="password">Password:</label>
        <input type="password" id="password" name="password" value="${user.password}" required>
        
        <label for="phone">Phone:</label>
        <input type="tel" id="phone" name="phone" value="${user.phone}" pattern="[0-9]{10}" required>
        
        <label for="security_question">Security Question:</label>
        <input type="text" id="security_question" name="security_question" value="${user.securityQuestion}" required>
        
        <label for="security_answer">Security Answer:</label>
        <input type="text" id="security_answer" name="security_answer" value="${user.securityAnswer}" required>
        
        <input type="submit" value="Update User">
    </form>
    
    <a href="./GetAllUsersServlet" class="back-link">← Back to User List</a>
</body>
</html>