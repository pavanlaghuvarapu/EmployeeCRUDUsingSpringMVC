<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>NAME</th>
			<th>EMAIL</th>
			<th>PHONE</th>
			<th>UPDATE</th>
			<th>DELETE</th>
		</tr>



		<c:forEach var="e" items="${list}">
			<tr>
				<td>${e.id}</td>
				<td>${e.name}</td>
				<td>${e.email}</td>
				<td>${e.phno}</td>
				<td><a href = "update?id=${e.id}">UPDATE</a></td>
				<td><a href = "delete?id=${e.id}">DELETE</a></td>


			</tr>




		</c:forEach>
	</table>

</body>
</html>