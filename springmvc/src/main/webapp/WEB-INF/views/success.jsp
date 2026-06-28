<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
      <%@page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Success page</title>
</head>
<body>
<div class=" text-center"><h1 class="text-center" >
${Header2 } </h1></div>

<hr>
<h1>

Welcome 
${user.username }

</h1>
<h1>Your Email is 
${user.email }</h1>
<h1> Your password is

${user.password }  


</h1>
</body>
</html>