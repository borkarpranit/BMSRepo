<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>balance</title>
</head>
<body>
	<h1>Balance Page</h1>
	<form action="check">
	<label for="acc">Account Number:</label>
	<input type="number" name="acc"> <br><br>
	
	<input type="submit" name="submit">
	<button formaction="back">Back</button> <br><br>

	<a href="logout">Log Out</a>
	</form>
</body>
</html>