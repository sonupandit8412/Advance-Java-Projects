<!DOCTYPE html>
<html>
<body bgcolor=red text=yellow>
<h1>
<%
String s1=request.getParameter("length");
String s2=request.getParameter("width");
String s3=request.getParameter("hight");
int x=Integer.parseInt(s1);
int y=Integer.parseInt(s2);
int z=Integer.parseInt(s3);
out.println("Cuboid Area      :  "+(x*y+y*x+z*x)*2+"<br>");
out.println("Cuboid volume    :  "+(x*y*z));
%>
<br>
<a href=arithmetic.html>>> Back</a></h1>
</body>
</html>