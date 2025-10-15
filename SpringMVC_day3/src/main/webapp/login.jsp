<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<style type="text/css">
	.form{
		border: 2px solid black;
		margin: 2%;	
		padding: 2%;
	}
</style>
</head>
<body>
	<form action="loginsuccess" class="form">
		Username : <input type="text" name="username"> <br>
		Password : <input type="password" name="password"> <br>
		<button type="submit">submit</button>
	</form>
	
	<a href="reg">register</a>
</body>
</html>