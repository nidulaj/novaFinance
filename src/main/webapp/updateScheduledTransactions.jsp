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
<title>Update Transaction</title>
<link rel="stylesheet" href="css/nidula/transaction.css">
</head>
<body>
<div class="header-placeholder"></div>
	<%
		int referenceNumber = Integer.parseInt(request.getParameter("referenceNumber"));
		int beneficiaryAccNum = Integer.parseInt(request.getParameter("beneficiaryAccNum"));
		String beneficayName = request.getParameter("beneficiaryName");
		String date = request.getParameter("date");
		double amount = Double.parseDouble(request.getParameter("amount"));
		String description = request.getParameter("description");
	%>

	<div class="full-content">
	<form class="transaction-form" action="scheduledUpdateServlet" method="post">
    <h2>Scheduled Transaction </h2>
    
    <div class="form-group">
      <label for="referenceNumber">Reference Number</label>
      <input type="text" id="referenceNumber" name="referenceNumber" value="<%=referenceNumber%>" required readOnly/>
    </div>
    
    <div class="form-group">
      <label for="accountNumber">Beneficiary Account Number</label>
      <input type="text" id="accountNumber" name="accountNumber" value="<%=beneficiaryAccNum%>" required />
    </div>
    
    <div class="form-group">
      <label for="accountHolder">Beneficiary Name</label>
      <input type="text" id="accountHolder" name="accountHolder" value="<%=beneficayName%>" required />
    </div>


    <div class="form-group">
      <label for="transactionType">Transaction Type</label>
      <select id="transactionType" name="transactionType" required>
        <option value="scheduled">Scheduled</option>
      </select>
    </div>
    
    <div class="form-group">
      <label for="date">Transaction Date</label>
      <input type="date" id="date" name="date" value="<%=date%>" required />

    </div>

    <div class="form-group">
      <label for="amount">Amount (LKR)</label>
      <input type="number" id="amount" name="amount" min="0" value="<%=amount%>" required />
    </div>

    <div class="form-group">
      <label for="description">Description</label>
      <textarea id="description" name="description" rows="3" placeholder="Reason or notes for transaction..." ><%=description%></textarea>
    </div>

    <button type="submit">Submit Transaction</button>
  </form></div>
  <div class="footer-placeholder"></div>
  <script src="script/headerFooter.js"></script>
</body>
</html>
