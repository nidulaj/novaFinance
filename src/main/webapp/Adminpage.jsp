<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="omindu.model.LoanModel, omindu.service.LoanController" %>
<%@ page import="java.util.List" %>    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="css/omindu/Adminpage.css">
</head>
<body>

    <div class="admin-container">
        <!-- Side Navigation -->
        <nav class="side-nav">
            <div class="logo">
                <span class="gold-text">Bank</span>Admin
            </div>
            <ul>
                <li class="active"><a href="Adminpage.jsp">Applications</a></li>
                <li><a href="allAccounts.jsp">Bank Accounts</a></li>
                <li><a href="regdisplay.jsp">Users</a></li>
                <li><a href="Display.jsp">Inquiries</a></li>
               
            </ul>
        </nav>

        <!-- Main Content -->
        <main class="main-content">
            <header>
                <h1>Loan Applications</h1>
                <div class="search-box">
                    <input type="text" id="searchInput" placeholder="Search applications...">
                    <button>Search</button>
                </div>
                
            </header>

            <!-- Applications Table -->
            <div class="applications-table">
			<table>
				    <tr>
				        <th>ID</th>
				        <th>fullName</th>
				        <th>accountNumber</th>
				        <th>email</th>
				        <th>phone</th>
				        <th>loanType</th>
				        <th>loanAmount</th>
				        <th>loanTerm</th>
				        <th>purpose</th>
				        <th>employmentStatus</th>
				        <th>income</th>
				        <th>Action</th>
				        
				    </tr>
            <%
                List<LoanModel> Loans = LoanController.getAllLoans();
                for (LoanModel Loan : Loans) {
            %>
                <tr>
                    <td><%= Loan.getApplication_id() %></td>
                    <td><%= Loan.getFullName() %></td>
                    <td><%= Loan.getAccountNumber() %></td>
                    <td><%= Loan.getEmail() %></td>
                    <td><%= Loan.getPhone() %></td>
                    <td><%= Loan.getLoanType() %></td>
                    <td><%= Loan.getLoanAmount() %></td>
                    <td><%= Loan.getLoanTerm() %></td>
                    <td><%= Loan.getPurpose() %></td>
                    <td><%= Loan.getEmploymentStatus() %></td>
                    <td><%= Loan.getIncome() %></td>
                   
                   <td>
                        <div class="action-buttons">
                           <form action="update.jsp" method="post">
							    <input type="hidden" name="Application_id" value="<%= Loan.getApplication_id() %>">
							    <input type="hidden" name="fullName" value="<%= Loan.getFullName() %>">
							    <input type="hidden" name="accountNumber" value="<%= Loan.getAccountNumber() %>">
							    <input type="hidden" name="email" value="<%= Loan.getEmail() %>">
							    <input type="hidden" name="phone" value="<%= Loan.getPhone() %>">
							    <input type="hidden" name="loanType" value="<%= Loan.getLoanType() %>">
							    <input type="hidden" name="loanAmount" value="<%= Loan.getLoanAmount() %>">
							    <input type="hidden" name="loanTerm" value="<%= Loan.getLoanTerm() %>">
							    <input type="hidden" name="purpose" value="<%= Loan.getPurpose() %>">
							    <input type="hidden" name="employmentStatus" value="<%= Loan.getEmploymentStatus() %>">
							    <input type="hidden" name="income" value="<%= Loan.getIncome() %>">
							    <button type="submit" name="updateButton">Update</button>
							</form>

                            <form action="DeletelServlet" method="post" onsubmit="return confirm('Are you sure you want to delete this application?');">
                                <input type="hidden" name="id" value="<%= Loan.getApplication_id() %>" >
                                <button type="submit" name="deleteButton">Delete</button>
                            </form>
                           
                        </div>
                    </td>
                   
                   
                </tr>
            <%
                }
            %>
				</table>

            </div>
        </main>
    </div>
    
   <script src="script/Admin.js"></script>
</body>
</html>