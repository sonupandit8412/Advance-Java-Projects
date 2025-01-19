<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Import Demo</title>
<link rel="icon" href="E:\icon.png"/>
</head>
<body bgcolor=yellow text=red>
<h1>
     <%@page import="java.util.*" %>
     <%Date d=new Date(); %>
     <%=d.getHours() %>:<%=d.getMinutes() %>:<%=d.getSeconds() %>
</h1>     
</body>
</html>