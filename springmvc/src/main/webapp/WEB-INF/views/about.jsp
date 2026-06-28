<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>About Page</title>
</head>
<body>
<%
Integer id = (Integer)request.getAttribute("id");

%>


<h1>This is the about page contents</h1>
<h2>The id of the person:<%=id %></h2>




</body>
</html>