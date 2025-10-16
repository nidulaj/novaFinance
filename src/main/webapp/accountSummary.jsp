<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="nidula.model.accountModel, nidula.service.accountController" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account Summary</title>
<link rel="stylesheet" href="css/nidula/accountSummary.css">
<link rel="stylesheet" href="css/nidula/header.css">
</head>
<body>
<div class="header-placeholder"></div>
<div class="container">

  <!-- Account 1 -->
<%
	Integer userId = (Integer) session.getAttribute("id");
	List<accountModel> accounts = accountController.getAllAccountByUserID(userId);
	for(accountModel account : accounts){

%> 
 
 <a href="accountHistory.jsp?accountNumber=<%= account.getAccountNumber() %>&balance=<%= account.getBalance() %>">
	<div class="account">
        <div class="summary-line">
            <span>Savings Account - <%= account.getAccountNumber() %></span>
            <span class="balance"><%= account.getBalance() %></span>
        </div>
    </div>
</a>
 
    
<%
    }
%>

<form action="accountInsertServlet" method="post" >
    <input type="submit" class="add-account-btn" name="addAccount" value="Add New Account">

</form>


</div>
<div class="footer-placeholder"></div>
  <script src="script/headerFooter.js"></script>
</body>
</html>