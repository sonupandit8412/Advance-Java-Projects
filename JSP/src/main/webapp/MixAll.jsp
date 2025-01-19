<!DOCTYPE html>
<%@page import="java.time.LocalDateTime"%>
<html>
<body bgcolor=cyan text=red>
<h1>
    <% out.println("Hello in java-JSP"); %><br>
    <%="Hello in jsp" %><br>
    
    <%! int count=0;%>
    <%out.println(++count); %><br>
    <label>This page is accessed <%=++count%> time</label>
    <br><br>
    <%@page import="java.util.*" %>
    <%Date d=new Date(); %>
    <%out.println(d); %><br>
    <br>
   
</h1>    
</body>
</html>