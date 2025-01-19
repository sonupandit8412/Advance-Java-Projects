<!DOCTYPE html>
<html>
<body bgcolor=red text=yellow>
<h1>
<%
String s1=request.getParameter("first");
int x=Integer.parseInt(s1);
double d1=3.141*x*x;
out.println("Circle area             :  "+d1+"<br>");
double d2=2*3.141*x;
out.println("Circle circumference    :  "+d2);
%>
<br>
<a href=arithmetic.html>>> Back</a>
</body>
</html>