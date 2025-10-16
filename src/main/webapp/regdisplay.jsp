<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Management System</title>
    <link rel="stylesheet" href="css/regdisplay.css">
   
</head>
<body>
<a href="Adminpage.jsp"><button class="return-btn">Return to Admin Dashboard</button></a>
    <h1>User Management System</h1><div class="search-box"></div>
    
    <div class="header-container">
        <a href="./GetAllUsersServlet" class="view-all-btn">Refresh List</a>
    </div>
    
    <div class="search-container">
        <form action="./GetAllUsersServlet" method="get">
            <input type="text" name="search" placeholder="Search by name, email, phone or security question..." 
                   value="${param.search}">
            <button type="submit">Search</button>
        </form>
    </div>
    
    <c:if test="${not empty requestScope.errorMessage}">
        <div class="error-message" style="color: red; margin: 15px 0; padding: 10px; background-color: #ffeeee;">
            <c:out value="${requestScope.errorMessage}"/>
        </div>
    </c:if>
    
    <c:if test="${not empty requestScope.successMessage}">
        <div class="success-message" style="color: green; margin: 15px 0; padding: 10px; background-color: #eeffee;">
            <c:out value="${requestScope.successMessage}"/>
        </div>
    </c:if>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Password</th>
                <th>Phone</th>
                <th>Security Question</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty userList}">
                    <tr>
                        <td colspan="6" style="text-align: center;">No users found</td>
                    </tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="user" items="${userList}">
                        <tr>
                            <td>${user.id}</td>
                            <td>${user.name}</td>
                            <td>${user.email}</td>
                            <td>${user.password}</td>
                            <td>${user.phone}</td>
                            <td class="security-question" title="${user.securityQuestion}">
                                ${user.securityQuestion}
                            </td>
                            <td class="action-buttons">
                                <a href="./EditUserServlet?id=${user.id}" class="edit-btn">Edit</a>
                                <a href="./DeleteUserServlet1?id=${user.id}" class="delete-btn" 
                                   onclick="return confirm('Are you sure you want to delete this user?')">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</body>
</html>
