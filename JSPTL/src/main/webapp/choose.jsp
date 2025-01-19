<html>
<body>
    <h1>
      <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
      <c:set var="a" value="0"/>
      <c:choose>
      <c:when test="${a>0 }">
      <c:out value="positive number"/>
      </c:when>
      <c:when test="${a<0}">
      <c:out value="Negative Number"/>
      </c:when>
      <c:otherWise value="Zero"/>
      </c:choose>
      </h1>
</body>
</html>