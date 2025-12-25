<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>account</title>
</head>
<body>
	<h1>Account Creation Page</h1>
	<form action="created">
	<label for="name">Customer Name:</label>
	<input type="text" name="name"> <br><br>
	
	<label for="address">Address:</label>
	<input type="text" name="address"> <br><br>
	
	<label for="account_no">Account Number:</label>
	<input type="number" name="account_no"> <br><br>
	
	<label for="age">Age:</label>
	<input type="number" name="age"> <br><br>
	
	<label for="Balance">Balance:</label>
	<input type="number" name="Balance"> <br><br>
	
	<input type="submit" name="submit">
	<button formaction="back">Back</button> <br><br>
	
	<a href="logout">Log Out</a>
	
	</form>
</body>
</html>