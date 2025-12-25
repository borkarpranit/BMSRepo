<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>transfer</title>
</head>
<body>
	<h1>Transfer Money page</h1>
	
	<form action="transforamount">
	<label for="from">From Account:</label>
	<input type="number" name="from"> <br><br>
	
	<label for="too">To Account:</label>
	<input type="number" name="too"> <br><br>
	
	<label for="amount">Amount:</label>
	<input type="number" name="amount"> <br><br>
	
	<input type="submit" name="submit">
	</form>
</body>
</html>