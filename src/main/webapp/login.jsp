<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Banking Login</title>

<link rel="stylesheet" href="css/login.css">

</head>

<body>

   <div class="login-container">
    <img src="images/Screenshot 2025-03-26 211802 (1).png" alt="Nova Finance Logo" class="logo">
    <h2>Welcome Back</h2>
    <form action="./LoginServlet" method="post">
        <div class="input-group">
            <label for="gmail">Email Address</label>
            <input type="email" id="gmail" name="gmail" placeholder="Enter your email" required>
        </div>
        
        <div class="input-group">
            <label for="password">Password</label>
            <div class="password-wrapper">
                <input type="password" id="password" name="password" placeholder="Enter your password" required>
            </div>
        </div>
        
        <button type="submit" class="btn">Sign In</button>
        
        <div class="links">
            <a onclick="openUserPass()" id="forgot-password-link">Forgot Password?</a>
            <a href="Register.jsp">Create Account</a>
        </div>
        <div class="contact-info">
            <p><i>✉</i> novafinance@gmail.com</p>
            <p><i>📞</i> 077 475 6454</p>
        </div>
    </form>
    
    <div class="security-info">
        Your information is securely encrypted
    </div>
</div>

    <script src="script/login.js"></script>
</body>


</html>
