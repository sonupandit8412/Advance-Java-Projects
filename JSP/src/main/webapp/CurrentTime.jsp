<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Current time </title>
<link rel="icon" href="E:\icon.png"/>
</head>
<body bgcolor=cyan text=red>
<h1>
     <%@page import="java.util.*"%>
     <% Date d=new Date(); %>
     <%=d.getHours()%>:<%=d.getMinutes() %>:<%=d.getSeconds() %><br>
     <% out.println(d.getHours()+" : "+d.getMinutes()+" : "+d.getSeconds()); %>
     <br>
     <%int x=d.getHours();
       int y=d.getMinutes();
       int z=d.getSeconds();
       out.println(x+":"+y+":"+z);%>
</h1>
</body>
</html>