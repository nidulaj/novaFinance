<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dewduni.con_model.con_Model" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update Inquiry Details</title>
   <link rel="stylesheet" type="text/css" href="./css/editInquiry.css">
</head>
<body>

<%
    // Get existing inquiry details from request attributes
    con_Model inquiry = (con_Model) request.getAttribute("inquiryDetails");
%>

<form action="UpdateServlet" method="post">
    <h2>Update Inquiry Details</h2>
    <table>
        <tr>
            <td><label for="id">ID:</label></td>
            <td><input type="text" id="id" name="id" value="<%= inquiry.getInquiryId() %>" readonly></td>
        </tr>
        <tr>
            <td><label for="name">Full Name:</label></td>
            <td><input type="text" id="name" name="name" value="<%= inquiry.getFullName() %>" required></td>
        </tr>
        <tr>
            <td><label for="email">Email:</label></td>
            <td><input type="email" id="email" name="email" value="<%= inquiry.getEmail() %>" required></td>
        </tr>
        <tr>
            <td><label for="phone">Phone Number:</label></td>
            <td><input type="tel" id="phone" name="phone" value="<%= inquiry.getPhoneNumber() %>"></td>
        </tr>
        <tr>
            <td><label for="account">Account Number:</label></td>
            <td><input type="text" id="account" name="account" value="<%= inquiry.getAccountNumber() %>"></td>
        </tr>
        <tr>
            <td><label for="subject">Subject:</label></td>
            <td>
                <select id="subject" name="subject" required>
                    <option value="account" <%= "account".equals(inquiry.getSubject()) ? "selected" : "" %>>Account Inquiry</option>
                    <option value="loan" <%= "loan".equals(inquiry.getSubject()) ? "selected" : "" %>>Loan Services</option>
                    <option value="investment" <%= "investment".equals(inquiry.getSubject()) ? "selected" : "" %>>Investment Services</option>
                    <option value="card" <%= "card".equals(inquiry.getSubject()) ? "selected" : "" %>>Credit/Debit Card</option>
                    <option value="digital" <%= "digital".equals(inquiry.getSubject()) ? "selected" : "" %>>Digital Banking</option>
                    <option value="other" <%= "other".equals(inquiry.getSubject()) ? "selected" : "" %>>Other Inquiry</option>
                </select>
            </td>
        </tr>
        <tr>
            <td><label for="message">Message:</label></td>
            <td><textarea id="message" name="message" rows="5" required><%= inquiry.getMessage() %></textarea></td>
        </tr>
    </table>
    <input type="submit" value="Update Inquiry">
</form>
</body>
</html>