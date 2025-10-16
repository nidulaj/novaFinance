<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

 <link rel="stylesheet" type="text/css" href="css/omindu/form.css">
</head>
<body>
<div class="header-placeholder"></div>
<div class="full-content">
	<div class="form-container">
        
        	<div class="form-header">
            <h1>Loan Application</h1>
            <p>Please fill out this form to request a loan</p>
        </div>
        
        <form action="./insertllServlet" method="post">
        
            <div class="form-section">
                <h2>Personal Information</h2>
                <div class="form-group">
                    <label for="fullName">Full Name</label>
                    <input type="text" name="fullName" required>
                </div>
                
                <div class="form-group">
                    <label for="accountNumber">Bank Account Number</label>
                    <input type="text" name="accountNumber" pattern="[0-9]{10}" maxlength="10" required>
                </div>
                
                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email" name="email" required>
                </div>
                
                <div class="form-group">
				    <label for="phone">Phone Number</label>
				    <input type="tel" id="phone" name="phone" pattern="[0-9]{10}" maxlength="10" required>
				</div>
            </div>
            
            <div class="form-section">
                <h2>Loan Details</h2>
                <div class="form-group">
                    <label for="loanType">Loan Type</label>
                    <select name="loanType" required>
                        <option value="">Select Loan Type</option>
                        <option value="Personal Loan">Personal Loan</option>
                        <option value="Home Loan">Home Loan</option>
                        <option value="Auto Loan">Auto Loan</option>
                        <option value="Education Loan">Education Loan</option>
                        <option value="Business Loan">Business Loan</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="loanAmount">Loan Amount ($)</label>
                    <input type="number" name="loanAmount" min="1000" step="100" required>
                </div>
                
                <div class="form-group">
                    <label for="loanTerm">Loan Term (months)</label>
                    <select name="loanTerm" required>
                        <option value="">Select Loan Term</option>
                        <option value="12">12 months</option>
                        <option value="24">24 months</option>
                        <option value="36">36 months</option>
                        <option value="48">48 months</option>
                        <option value="60">60 months</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="purpose">Loan Purpose</label>
                    <textarea  name="purpose" rows="3" required></textarea>
                </div>
            </div>
            
            <div class="form-section">
                <h2>Employment Information</h2>
                <div class="form-group">
                    <label for="employmentStatus">Employment Status</label>
                    <select name="employmentStatus" required>
                        <option value="">Select Employment Status</option>
                        <option value="Employed">Employed</option>
                        <option value="Self-Employed">Self-Employed</option>
                        <option value="Unemployed">Unemployed</option>
                        <option value="Retired">Retired</option>
                        <option value="Student">Student</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="income">Monthly Income ($)</label>
                    <input type="number" name="income" min="0" step="100" required>
                </div>
            </div>
            
            <div class="form-footer">
                <div class="form-group checkbox-group">
                    <input type="checkbox" id="terms" name="terms" required>
                    <label for="terms">I agree to the terms and conditions</label>
                </div>
                
                <button type="submit" class="submit-btn">Submit Application</button>
            </div>
        </form>
        
        
    </div>
</div>
     

      <div class="footer-placeholder"></div>
  <script src="script/headerFooter.js"></script>
	<script src="script/form.js"></script>
</body>
</html>