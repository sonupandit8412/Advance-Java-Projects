<!DOCTYPE html>

<html>
<body bgcolor=green text=yellow>
<h1>
    <%mvc.Result r=(mvc.Result)request.getAttribute("result"); %>
    Hall Tiket Number: <%=r.getHno() %><br>
    C: <%=r.getC() %><br>
    Cpp: <%=r.getCpp() %><br>
    Java: <%=r.getJava() %> 
    </h1>
</body>
</html>