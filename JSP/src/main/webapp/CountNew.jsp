<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor=yellow text=red;>
<h1>
    <jsp:declaration>
    int count=0;
    </jsp:declaration>
    This page has been accessed
    <jsp:expression>
    ++count
    </jsp:expression>
    times
</h1>    
</body>
</html>