<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
       <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form:form action = "merge" modelAttribute = "emp">
	ID:<form:input readonly = "true" path="id"/><br>
	NAME:<form:input path="name"/><br>
	EMAIL:<form:input path="email"/><br>
	PHONENO:<form:input path="phno"/><br>

<input type = "submit" value = "UPDATE">
</form:form>

</body>
</html>