<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<link rel="stylesheet" href="css/omindu/update.css">

</head>
<body>

<%
    String Application_id = request.getParameter("Application_id");
    String fullName = request.getParameter("fullName");
    String accountNumber = request.getParameter("accountNumber");
    String email = request.getParameter("email");
    String phone = request.getParameter("phone");
    String loanType = request.getParameter("loanType");
    String loanAmount = request.getParameter("loanAmount");
    String loanTerm = request.getParameter("loanTerm");
    String purpose = request.getParameter("purpose");
    String employmentStatus = request.getParameter("employmentStatus");
    String income = request.getParameter("income");
%>

<form action="UpdatelServlet" method="post">
    <div class="form-section">
        <h2>Personal Information</h2>
        
        <div class="id">
            <label for="Application_id">Application ID</label>
            <input type="text" id="Application_id" name="Application_id" value="<%=Application_id%>" readonly>
        </div>

        <div class="form-group">
            <label for="fullName">Full Name</label>
            <input type="text" name="fullName" value="<%=fullName%>" required>
        </div>
        
        <div class="form-group">
            <label for="accountNumber">Bank Account Number</label>
            <input type="text" name="accountNumber" value="<%=accountNumber%>" required>
        </div>
        
        <div class="form-group">
            <label for="email">Email Address</label>
            <input type="email" name="email" value="<%=email%>" required>
        </div>
        
        <div class="form-group">
            <label for="phone">Phone Number</label>
            <input type="tel" name="phone" value="<%=phone%>" required>
        </div>
    </div>
    
    <div class="form-section">
        <h2>Loan Details</h2>
        <div class="form-group">
            <label for="loanType">Loan Type</label>
            <select name="loanType" required>
                <option value="Personal Loan" <%= "Personal Loan".equals(loanType) ? "selected" : "" %>>Personal Loan</option>
                <option value="Home Loan" <%= "Home Loan".equals(loanType) ? "selected" : "" %>>Home Loan</option>
                <option value="Auto Loan" <%= "Auto Loan".equals(loanType) ? "selected" : "" %>>Auto Loan</option>
                <option value="Education Loan" <%= "Education Loan".equals(loanType) ? "selected" : "" %>>Education Loan</option>
                <option value="Business Loan" <%= "Business Loan".equals(loanType) ? "selected" : "" %>>Business Loan</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="loanAmount">Loan Amount ($)</label>
            <input type="number" name="loanAmount" value="<%=loanAmount%>" min="1000" step="100" required>
        </div>
        
        <div class="form-group">
            <label for="loanTerm">Loan Term (months)</label>
            <select name="loanTerm" required>
                <option value="12" <%= "12".equals(loanTerm) ? "selected" : "" %>>12 months</option>
                <option value="24" <%= "24".equals(loanTerm) ? "selected" : "" %>>24 months</option>
                <option value="36" <%= "36".equals(loanTerm) ? "selected" : "" %>>36 months</option>
                <option value="48" <%= "48".equals(loanTerm) ? "selected" : "" %>>48 months</option>
                <option value="60" <%= "60".equals(loanTerm) ? "selected" : "" %>>60 months</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="purpose">Loan Purpose</label>
            <input type="text" name="purpose" value="<%=purpose%>" required>
        </div>
    </div>
    
    <div class="form-section">
        <h2>Employment Information</h2>
        <div class="form-group">
            <label for="employmentStatus">Employment Status</label>
            <select name="employmentStatus" required>
                <option value="Employed" <%= "Employed".equals(employmentStatus) ? "selected" : "" %>>Employed</option>
                <option value="Self-Employed" <%= "Self-Employed".equals(employmentStatus) ? "selected" : "" %>>Self-Employed</option>
                <option value="Unemployed" <%= "Unemployed".equals(employmentStatus) ? "selected" : "" %>>Unemployed</option>
                <option value="Retired" <%= "Retired".equals(employmentStatus) ? "selected" : "" %>>Retired</option>
                <option value="Student" <%= "Student".equals(employmentStatus) ? "selected" : "" %>>Student</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="income">Monthly Income ($)</label>
            <input type="number" name="income" value="<%=income%>" min="0" step="100" required>
        </div>
    </div>
    
    <div class="form-footer">
        <button type="submit" class="submit-btn">Submit Application</button>
    </div>
</form>

<script src="script/update.js"></script>

</body>
</html>