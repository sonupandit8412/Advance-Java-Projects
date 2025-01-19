<!DOCTYPE html>
<html>
<body bgcolor=red text=yellow>
<h1>
<%
String s1=request.getParameter("first");
String s2=request.getParameter("second");
String s3=request.getParameter("third");
int x=Integer.parseInt(s1);
int y=Integer.parseInt(s2);
int z=Integer.parseInt(s3);
out.println("Treangle Area      :  "+(x*y)/2+"<br>");
out.println("Triangle Perameter :  "+(x+y+z));
%>
<br>
<a href=arithmetic.html>>> Back</a></h1>
</body>
</html>