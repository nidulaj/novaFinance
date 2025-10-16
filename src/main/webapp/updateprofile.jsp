<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Profile</title>
    <link rel="stylesheet" href="css/update_profile.css">
</head>
<body>
<div class="header-placeholder"></div>

<%
    String id = request.getParameter("id");
    String name = request.getParameter("name");
    String gmail = request.getParameter("gmail");
    String password = request.getParameter("password");
    String phone = request.getParameter("phone");
%>

<div class="full-content">
	<div class="container">
    <div class="profile-card">
        <h2>Update Profile</h2>
        <form action="./UpdateProfileServlet" method="post">
    <table>
        <tr>
            <td><label for="id">ID:</label></td>
            <td><input type="text" id="id" name="id" value="${user.id}" readonly></td>
        </tr>
        <tr>
            <td><label for="name">Name:</label></td>
            <td><input type="text" id="name" name="name" value="${user.name}" required></td>
        </tr>
        <tr>
            <td><label for="gmail">Email:</label></td>
            <td><input type="email" id="gmail" name="gmail" value="${user.email}" required></td>
        </tr>
        <tr>
            <td><label for="password">Password:</label></td>
            <td><input type="password" id="password" name="password" value="${user.password}" required></td>
        </tr>
        <tr>
            <td><label for="phone">Phone:</label></td>
            <td><input type="tel" id="phone" name="phone" value="${user.phone}" 
                      pattern="[0-9]{10}" title="10 digit phone number" required></td>
        </tr>
        <tr>
            <td><label for="securityQuestion">Security Question:</label></td>
            <td>
                <select id="securityQuestion" name="securityQuestion" required>
                    <option value="">Select a security question</option>
                    <option value="What was your first pet's name?" 
                        ${user.securityQuestion == 'What was your first pet\'s name?' ? 'selected' : ''}>
                        What was your first pet's name?
                    </option>
                    <option value="What is your mother's maiden name?" 
                        ${user.securityQuestion == 'What is your mother\'s maiden name?' ? 'selected' : ''}>
                        What is your mother's maiden name?
                    </option>
                    <option value="What was the name of your first school?" 
                        ${user.securityQuestion == 'What was the name of your first school?' ? 'selected' : ''}>
                        What was the name of your first school?
                    </option>
                    <option value="What city were you born in?" 
                        ${user.securityQuestion == 'What city were you born in?' ? 'selected' : ''}>
                        What city were you born in?
                    </option>
                    <option value="What is your favorite book?" 
                        ${user.securityQuestion == 'What is your favorite book?' ? 'selected' : ''}>
                        What is your favorite book?
                    </option>
                </select>
            </td>
        </tr>
        <tr>
            <td><label for="securityAnswer">Security Answer:</label></td>
            <td><input type="text" id="securityAnswer" name="securityAnswer" 
                      value="${user.securityAnswer}" required></td>
        </tr>
    </table>
    <input type="submit" value="Update Profile">
    
    <%-- Display error message if present --%>
    <c:if test="${not empty errorMessage}">
        <div class="error-message" style="color: red; margin-top: 10px;">
            ${errorMessage}
        </div>
    </c:if>
</form>
    </div>
</div>
</div>
<div class="footer-placeholder"></div>
    
    
    <script src="script/headerFooter.js"></script>

</body>
</html>
