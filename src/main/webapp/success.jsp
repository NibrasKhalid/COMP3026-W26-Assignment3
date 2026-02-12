<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.nk.week2.model.RegisterForm" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    RegisterForm user = (RegisterForm) request.getAttribute("user");
%>

<h1>Registration Successful!</h1>

<% if (user != null) { %>

    <h3>User Details:</h3>
    Username: <%= user.getUsername() %> <br>
    Password (Hashed): <%= user.getPassword() %> <br>
    Email: <%= user.getEmail() %> <br>
    Mobile: <%= user.getMob() %>

<% } %>
</body>
</html>