<%@page import="com.mvc.vehcile.entity.Vehcile"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Updated Vehcile details</title>
</head>
<body>
<h1>Upadate vehcile Details</h1>
<% 
  Vehcile vehcile = (Vehcile) request.getAttribute("VehcileObject");
%>

<h1>Enter Updated Details</h1>
<form action="update-by-id" method="post">
<input type="number" value="<%=vehcile.getId() %>" name="VehcileId" readonly="readonly">
<input type="text" value="<%=vehcile.getModel()%>" name="Model"><br>
<input type="color" value="<%=vehcile.getBrand() %>" name="Brand"><br>
<input type="text" value="<%=vehcile.getType() %>" name="Type"> <br>
<input type="text" value="<%=vehcile.getColor()%>" name="color"><br>
<input type="submit" value="UPDATE Vehcile">
</form>
<h2>
<a href="index.jsp">Go Back to Dashboard</a>
</h2>
</body>
</html>