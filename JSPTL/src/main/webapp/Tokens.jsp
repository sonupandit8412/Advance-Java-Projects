<!DOCTYPE html>
<html>
<body>
   <h1>
    <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <c:forTokens var="s" items="Welcome to jstl" delims=" ">
    <c:out value="${s}"/><br>
    </c:forTokens>
    </h1>
</body>
</html>