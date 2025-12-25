

<%@page import="com.mvc.vehcile.entity.Vehcile"%>
<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vehicle List</title>
</head>
<body>

	<%
    List<Vehcile> vehcileList = (List<Vehcile>) request.getAttribute("vehcileList");
%>

	<table border="1">
		<tr>
			<th>Id</th>
			<th>Model</th>
			<th>Brand</th>
			<th>Type</th>
			<th>Price</th>
			<th>Color</th>
			<th>Actions</th>
		</tr>

		<% if (vehcileList != null) {
        for (Vehcile vehcile : vehcileList) { %>
		<tr>
			<td><%= vehcile.getId() %></td>
			<td><%= vehcile.getModel() %></td>
			<td><%= vehcile.getBrand() %></td>
			<td><%= vehcile.getType() %></td>
			<td><%= vehcile.getPrice() %></td>
			<td><%= vehcile.getColor() %></td>
			<td><a href="find-by-id?vehcileId=<%= vehcile.getId() %>">Update</a>
				| <a href="delete-by-id?vehcileId=<%= vehcile.getId() %>">Delete</a>
			</td>
		</tr>
		<%  } } else { %>
		<tr>
			<td colspan="7">No vehicles available.</td>
		</tr>
		<% } %>
	</table>

	<h2>
		<a href="index.jsp">Go back to Dashboard</a>
	</h2>

</body>
</html>