<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
<div align="center">
		<h1>Registration Form</h1>

		<!-- form action ="RegisterServlet" method="post"> -->
		<form action="<%=request.getContextPath()%>/RegisterServlet"
			method="post">
			<table style="width: 80%">
				<tr>
					<td>Username: </td>
					<td><input type="text" name="username" required /></td>
				</tr>
				<tr>
					<td>Password:</td>
					<td><input type="password" name="password" required /></td>
				</tr>
				<tr>
					<td>Mobile Number: </td>
					<td><input type="text" pattern="[0-9]{10}" name="mob"  required /></td>
				</tr>
				<tr>
					<td>Email: </td>
					<td><input type="email" name="email" required /></td>
				</tr>
			</table>
			<input type="submit" value="Submit" />
		</form>
	</div>

</body>
</html>