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
<title>Bill Payment</title>
<link rel="stylesheet" href="css/nidula/billPayment.css">
</head>
<body>
<div class="header-placeholder"></div>
	<div class="full-content">
	<form class="bill-form" action="billPaymentInsertServlet" method="post">
    <h2>Bill Payment</h2>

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
      <label for="billType">Bill Type</label>
      <select id="billType" name="billType" required>
        <option value="">--Select Bill Type--</option>
        <option value="electricity">Electricity Bill</option>
        <option value="water">Water Bill</option>
        <option value="telephone">Telephone Bill</option>
      </select>
    </div>

    <div class="form-group">
      <label for="billNumber">Bill Number</label>
      <input type="text" id="billNumber" name="billNumber" required />
    </div>

    <div class="form-group">
      <label for="amount">Amount (LKR)</label>
      <input type="number" id="amount" name="amount" min="0" required />
    </div>

    <button type="submit">Pay Bill</button>
  </form></div>
  <div class="footer-placeholder"></div>
  <script src="script/headerFooter.js"></script>
</body>
</html>