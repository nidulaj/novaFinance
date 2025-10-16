<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error Page</title>
<link rel="stylesheet" href="css/nidula/error.css">
</head>
<body>

<div class="glass-container">
    <h2>Oops! Something Went Wrong</h2>

    <c:if test="${not empty error}">
        <p class="error-message">${error}</p>
    </c:if>

    <a href="transaction.jsp">
        <button class="return-btn" type="button">Return to Transaction</button>
    </a>
</div>

</body>
</html>
