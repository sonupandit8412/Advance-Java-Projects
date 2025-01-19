<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Books List</title>
</head>
<body bgcolor=red text=yellow>
   <h1>
     <%pageContext.setAttribute("book1","Head First Java",pageContext.PAGE_SCOPE); %>
     <%pageContext.setAttribute("book2","SCJP By Kanti Sirra",pageContext.REQUEST_SCOPE);%>
     <%pageContext.setAttribute("book3","Core java By Mansani",pageContext.SESSION_SCOPE);%>
     <%pageContext.setAttribute("book4","Java2 complete refrence",pageContext.APPLICATION_SCOPE);%>
     
     ${pageScope.book1}<br>
     ${requestScope.book2}<br>
     ${sessionScope.book3}<br>
     ${applicationScope.book4}<br>
   </h1>  
</body>
</html>