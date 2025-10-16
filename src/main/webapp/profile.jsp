<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Profile</title>
 <link rel="stylesheet" href="css/profile.css">
</head>
<body>
<div class="header-placeholder"></div>
<div class="full-content">
	<div class="container">
    <div class="profile-card">
        <div class="profile-img"></div>
        <h1>User Profile</h1>
        <ul class="profile-info">
            <li><label>ID:</label> <span>${user.id}</span></li>
            <li><label>Name:</label> <span>${user.name}</span></li>
            <li><label>Email:</label> <span>${user.email}</span></li> 
            <li><label>Password:</label> <span>.......</span></li> 
            <li><label>Phone:</label> <span>${user.phone}</span></li>
            <li><label>Security Answer:</label> <span>.......</span></li>
           
        </ul>

        <div class="button-container">
            <a href="updateprofile.jsp?id=${user.id}&name=${user.name}&email=${user.email}&password=${user.password}&phone=${user.phone}&securityQuestion=${user.securityAnswer}&securityAnswer=${user.securityQuestion}" 
               class="btn update-btn">Update</a>
               <a href="home.jsp" 
               class="btn update-btn">Home</a>
            <form action="./DeleteUserServlet" method="post" onsubmit="return confirm('Are you sure you want to delete this profile?');" style="margin: 0;">
                <input type="hidden" name="id" value="${user.id}" />
                <button type="submit" class="btn delete-btn">Delete</button>
            </form>
        </div>

        <button onclick="openUserProfile()" class="btn staff-btn">Staff Login</button>
    </div>
</div>
</div>

<div class="footer-placeholder"></div>
    
    
<script src="script/headerFooter.js"></script>

<script src="script/profile.js"></script>
</body>
</html>