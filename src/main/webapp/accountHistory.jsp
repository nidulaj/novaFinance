<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="nidula.model.transactionModel, nidula.service.transactionController, nidula.model.billPaymentModel, nidula.service.billPaymentController" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account History</title>
<link rel="stylesheet" href="css/nidula/accountHistory.css">
</head>
<body>
<div class="header-placeholder"></div>
	<%
		int accNum  = Integer.parseInt(request.getParameter("accountNumber"));
		double balance = Double.parseDouble(request.getParameter("balance"));
		transactionController.setCurrentAccNum(accNum);
		billPaymentController.setCurrentAccNum(accNum);
	%>
<div class="container">
    <div class="account-info">
      <h1>Account Number: <%=accNum%></h1>
      <p>Current Balance: LKR <%=balance%></p>
    </div>

    <div class="table-container">
      <div class="table-header">
        <h2>Transaction History</h2>
        <a href= "scheduledTransactions.jsp"><button class = "scheduled-btn">Manage Scheduled Transactions</button></a>
      </div>

      <div class="search-bar">
        <input type="text" id="transactionInput" placeholder="Search by Beneficiary Account Number...">
      </div>
      <div class="scroll-table">
        <div class="custom-table">
          <div class="custom-row header-row">
            <div class="custom-header">Beneficiary Account Number</div>
            <div class="custom-header">Beneficiary Name</div>
            <div class="custom-header">Type</div>
            <div class="custom-header">Date</div>
            <div class="custom-header">Amount (LKR)</div>
            <div class="custom-header">Description</div>
          </div>
          
<%
	List<transactionModel> transactions = transactionController.getAllData();
	for(transactionModel transaction : transactions){
%>
          <div class="custom-row">
            <div class="custom-cell" id="accNum" ><%=transaction.getBeneficiaryAccountNumber() %></div>
            <div class="custom-cell"><%=transaction.getBeneficiaryName() %></div>
            <div class="custom-cell"><%=transaction.getType()%></div>
            <div class="custom-cell"><%=transaction.getDate() %></div>
            <div class="custom-cell"><%=transaction.getAmount() %></div>
            <div class="custom-cell"><%=transaction.getDescription() %></div>
          </div>
<%
    }
%>
        </div>
      </div>
    </div>

    <div class="table-container">
      <h2>Bill Payment History</h2>
      <div class="search-bar">
        <input type="text" id="billInput" placeholder="Search by Bill Number...">
      </div>
      <div class="scroll-table">
        <div class="custom-table">
          <div class="custom-row header-row">
            <div class="custom-header">Bill Type</div>
            <div class="custom-header">Bill Number</div>
            <div class="custom-header">Amount (LKR)</div>
          </div>
<%
	List<billPaymentModel> billPayments = billPaymentController.getAllData();
	for(billPaymentModel billPayment : billPayments){
%>
          <div class="custom-row">
            <div class="custom-cell"><%=billPayment.getBillType() %></div>
            <div class="custom-cell" id = "BillNum"><%=billPayment.getBillNumber() %></div>
            <div class="custom-cell"><%=billPayment.getAmount()%></div>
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
<script src="script/nidula/accountHistory.js"></script>

  
  
</body>
</html>
