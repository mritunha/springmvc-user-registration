<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home page</title>
</head>
<body>
<%
String st=(String)  request.getAttribute("name");
List<String> friends=(List<String> ) request.getAttribute("fri");
%>

<h1> This is home page</h1>
<h1>My name is :<%=st %> </h1>


<%
for(String s: friends){
	out.println(s);
}



%>
</body>
</html>