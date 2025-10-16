<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="nidula.model.accountModel, nidula.service.accountController" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Accounts</title>
    <link rel="stylesheet" href="css/nidula/allAccounts.css">
</head>
<body>
<a href="Adminpage.jsp"><button class="return-btn">Return to Admin Dashboard</button></a>
<div class="search-box"></div>
    <div class="container">
        <div class="table-container">
            <h2>All Accounts</h2>
            <div class="search-bar">
                <input type="text" id="accountInput" placeholder="Search by Account Number...">
            </div>
            <div class="scroll-table">
                <div class="custom-table">
                    <div class="custom-row header-row">
                        <div class="custom-header">Account Number</div>
                        <div class="custom-header">Balance</div>
                        <div class="custom-header">User ID</div>
                        <div class="custom-header"></div>
                    </div>
<%
    List<accountModel> accounts = accountController.getAllAccount();
    for(accountModel account : accounts){
%>
                    <div class="custom-row">
                        <div class="custom-cell" id="accNum"><%= account.getAccountNumber() %></div>
                        <div class="custom-cell"><%= account.getBalance() %></div>
                        <div class="custom-cell"><%= account.getUserId() %></div>
                        <div class="custom-cell">
                            <form action="accountDeleteServlet" method="post">
                               <input type="hidden" name="accNum" value="<%= account.getAccountNumber() %>" />

                                <button class="delete-btn">Delete</button>
                            </form>
                        </div>
                    </div>
<%
    }
%>
                </div>
            </div>
        </div>
    </div>

<script src="script/nidula/allAccount.js"></script>
</body>
</html>
