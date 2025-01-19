<!DOCTYPE html>
<html>
<body bgcolor=yellow text=red>
   <h1>
   <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
   <c:forEach var="i" begin="1" end="10" step="1">
   <c:out value="${i}"/><br>
   </c:forEach>
   </h1>
</body>
</html>