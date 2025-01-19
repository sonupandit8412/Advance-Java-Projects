<!DOCTYPE html>
<html>
<body bgcolor=red text=yellow>
<h1>
<%
String s1=request.getParameter("length");

int x=Integer.parseInt(s1);

out.println("Cube Area      :  "+(x*x)*6+"<br>");
out.println("Cube volume    :  "+(x*x*x));
%>
<br>
<a href=arithmetic.html>>> Back</a></h1>
</body>
</html>