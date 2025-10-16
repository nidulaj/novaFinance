<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="nidula.model.transactionModel, nidula.service.transactionController" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Scheduled Transactions</title>
<link rel="stylesheet" href="css/nidula/scheduledTransactions.css">
</head>
<body>
<div class="header-placeholder"></div>
<div class="container">
	<div class="table-container">
      <h2>Scheduled Transactions</h2>
      <div class="search-bar">
        <input type="text" id="transactionInput" placeholder="Search by Beneficiary Account Number...">
      </div>
      <div class="scroll-table">
        <div class="custom-table">
          <div class="custom-row header-row">
            <div class="custom-header">Beneficiary Account Number</div>
            <div class="custom-header">Beneficiary Name</div>
            <div class="custom-header">Scheduled Date</div>
            <div class="custom-header">Amount (LKR)</div>
            <div class="custom-header">Description</div>
            <div class="custom-header"></div>
            <div class="custom-header"></div>
          </div>
<%
	List<transactionModel> allScheduledTransactions = transactionController.getAllscheduledTransactions();
	for(transactionModel allScheduledTransaction : allScheduledTransactions){
%>
          <div class="custom-row">
            <div class="custom-cell" id="accNum"><%=allScheduledTransaction.getBeneficiaryAccountNumber() %></div>
            <div class="custom-cell"><%=allScheduledTransaction.getBeneficiaryName() %></div>
            <div class="custom-cell"><%=allScheduledTransaction.getDate() %></div>
            <div class="custom-cell"><%=allScheduledTransaction.getAmount() %></div>
            <div class="custom-cell"><%=allScheduledTransaction.getDescription() %></div>
            <div class="custom-cell">
            	<a href="updateScheduledTransactions.jsp?referenceNumber=<%= allScheduledTransaction.getReferenceNumber() %>&beneficiaryAccNum=<%= allScheduledTransaction.getBeneficiaryAccountNumber() %>&beneficiaryName=<%= allScheduledTransaction.getBeneficiaryName() %>&date=<%= allScheduledTransaction.getDate() %>&amount=<%= allScheduledTransaction.getAmount() %>&description=<%= allScheduledTransaction.getDescription() %>">


      				<button class= "update-btn">Update</button>
      			</a>
      		</div>
            <div class="custom-cell">
            	<form action="scheduledDeleteServlet" method="Post">
      				<input type="hidden" name="refNum" value="<%=allScheduledTransaction.getReferenceNumber()%>" />
      				<button class= "delete-btn">Delete</button>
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
	<div class="footer-placeholder"></div>
  <script src="script/headerFooter.js"></script>
<script src="script/nidula/scheduledTransactions.js"></script>
	
</body>
</html>