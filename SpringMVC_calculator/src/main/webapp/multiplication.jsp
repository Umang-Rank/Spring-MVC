<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<style type="text/css">
	.pos{
		visibility: hidden;
	}
</style>
</head>
<body>
	<form action="result">
		Number 1 : <input type="number" name="n1"><br><br>
		Number 2 : <input type="number" name="n2"><br>
		<input class="pos" type="text" name="sign" value="*"><br>
		<button type="submit">MULTIPLICATION</button>
	</form>
</body>
</html>