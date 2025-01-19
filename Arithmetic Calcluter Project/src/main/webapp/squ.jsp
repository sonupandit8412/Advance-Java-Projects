<!DOCTYPE html>
<html>
<body bgcolor=red text=yellow>
<h1>
<%
String s1=request.getParameter("first");

int x=Integer.parseInt(s1);

out.println("Square Area      :  "+(x*x)+"<br>");
out.println("Square Perameter :  "+(x+x)*2);
%>
<br>
<a href=arithmetic.html>>> Back</a>
</body>
</html>