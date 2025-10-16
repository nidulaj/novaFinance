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
<title>Bank Transaction</title>
<link rel="stylesheet" href="css/nidula/transaction.css">
</head>
<body>
<div class="header-placeholder"></div>
	<div class="full-content">
	<form class="transaction-form" action="transactionInsertServlet" method="post">
    <h2>Bank Transaction Form</h2>
    
    <div class="form-group">
      <label for="transactionAccount">Select the account</label>
      <select id="transactionAccount" name="transactionAccount" required>
        <option value="">--Select--</option>
<%
	Integer userId = (Integer) session.getAttribute("id");
	List<accountModel> accounts = accountController.getAllAccountByUserID(userId);
	for(accountModel account : accounts){

%> 
        <option value="<%= account.getAccountNumber() %>"><%= account.getAccountNumber() %></option>
<%
    }
%>
      </select>
    </div>
    
    <div class="form-group">
      <label for="accountNumber">Beneficiary Account Number</label>
      <input type="text" id="accountNumber" name="accountNumber" required />
    </div>
    
    <div class="form-group">
      <label for="accountHolder">Beneficiary Name</label>
      <input type="text" id="accountHolder" name="accountHolder" required />
    </div>


    <div class="form-group">
      <label for="transactionType">Transaction Type</label>
      <select id="transactionType" name="transactionType" required>
        <option value="">--Select--</option>
        <option value="now">Now</option>
        <option value="scheduled">Scheduled</option>
      </select>
    </div>
    
    <div class="form-group">
      <label for="date">Transaction Date</label>
      <input type="date" id="date" name="date" required />

    </div>

    <div class="form-group">
      <label for="amount">Amount (LKR)</label>
      <input type="number" id="amount" name="amount" min="0" required />
    </div>

    <div class="form-group">
      <label for="description">Description</label>
      <textarea id="description" name="description" rows="3" placeholder="Reason or notes for transaction..."></textarea>
    </div>

    <button type="submit">Submit Transaction</button>
  </form></div>
  <div class="footer-placeholder"></div>
  <script src="script/headerFooter.js"></script>
<script src="script/nidula/transactions.js"></script>
</body>
</html>
