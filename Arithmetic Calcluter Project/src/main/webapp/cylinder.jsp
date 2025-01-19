<!DOCTYPE html>
<html>
<body bgcolor=red text=yellow>
<h1>
<%
String s1=request.getParameter("first");
String s2=request.getParameter("second");

int r=Integer.parseInt(s1);
int h=Integer.parseInt(s2);

out.println("Cylinder Total surface Area      :  "+(r*3.14*r+r*h*3.14)*2+"<br>");
out.println("Cylender curved surface Area     :  "+(2*3.14*r*h)+"<br>");
out.println("Cylender volume      :  "+(3.14*r*r*h)+"<br><br>");
out.println("Sphere volume        :  "+(3.14*r*r*r*4)*3+"<br>");
out.println("Half Sphere volume   :  "+(3.14*r*r*r*2)*3+"<br><br>");
out.println("Cone  Volume         :  "+(3.14*r*r*h)/3+"<br>");



%>
<br>
<a href=arithmetic.html>>> Back</a></h1>
</body>
</html>