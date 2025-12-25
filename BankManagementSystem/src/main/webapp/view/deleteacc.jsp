<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Account Deletion Page</h1>
	<form action="deleted">
	
	<label for="account_no">Account Number:</label>
	<input type="number" name="account_no"> <br><br>
	
	<input type="submit" name="submit">
	<button formaction="back">Back</button> <br><br>

	<a href="logout">Log Out</a>
	
	</form>
</body>
</html>