<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="css/header.css">
</head>
<body>
	<header class="bank-header">
        <div class="header-container">
            <div class="logo-container">
                <img src="images/Screenshot 2025-03-26 211802 (1).png" alt="Nova Finance Logo" class="bank-logo">
                <span class="bank-name">Nova Finance</span>
            </div>

            <nav class="nav-container">
                <ul class="nav-menu">
                    <li class="nav-item">
                        <a href="home.jsp">
                            <i class="fas fa-tachometer-alt"></i> Home
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="transaction.jsp">
                            <i class="fas fa-wallet"></i> Transaction
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="billPayment.jsp">
                            <i class="fas fa-exchange-alt"></i> Bill payment
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="form.jsp">
                            <i class="fas fa-credit-card"></i> Loan
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="accountSummary.jsp">
                            <i class="fas fa-chart-line"></i> Account Summary
                        </a>
                    </li>
                </ul>
                
                <% if (session.getAttribute("name") == null) { %>
        <!-- Show Login if user not logged in -->
       
    <% } else { %>
        <!-- Show Profile and Logout if user is logged in -->
        <a href="profile.jsp" class="user-link">Profile
    <div class="user-avatar notification-badge animated-avatar">
        <%= ((String)session.getAttribute("name")).substring(0, 2).toUpperCase() %>
    </div>
</a>
            <div class="user-menu">
    <a href="profile.jsp" style="text-decoration: none; color: inherit;">
        <span class="user-name"><%= session.getAttribute("name") %></span>
    </a>
</div>

        <form action="./LogoutServlet" method="post" style="display:inline;">
            <button type="submit" class="logout-btn">Logout</button>
        </form>
    <% } %>

               
            </nav>
        </div>
    </header>
</body>
</html>