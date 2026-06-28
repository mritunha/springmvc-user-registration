<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Help page</title>
</head>
<body>
<%
String name=(String)request.getAttribute("name");
Integer id= (Integer)request.getAttribute("id");

%>
<h1>  Name is:<%=name %> the id is <%=id%>
</h1>
</body>
</html>