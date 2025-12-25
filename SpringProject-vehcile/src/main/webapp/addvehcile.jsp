<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Enter vehicle details</h1>
	<form action="add-vehcile" method="post">
		<input type="text" placeholder="Enter model" name="model"><br>
		<input type="text" placeholder="Enter brand" name="brand"><br>
		<input type="text" placeholder="Enter type" name="type"><br>
		<input type="number" placeholder="Enter price" name="price"><br>
		<input type="text" placeholder="Enter color" name="color"><br>
		<input type="submit" value="ADD VEHICLE">

	</form>
</body>
</html>