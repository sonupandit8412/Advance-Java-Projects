<!DOCTYPE html>
<html>
<body bfcolor=red  text=yellow>
    <table border=10>
    <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <%@taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
    <sql:setDataSourse var="con"
    driver="oracle.jdbc.driver.OracleDriver"
    url="jdbc:oracle:thin:@localhost:1521:orcl"
    user="MYDB"  password="MYDB123"/>
    
    <sql:query var="rs" datasource="${con}"
    sql="select * from student"/>
    <c:forEach var="record" items="${rs.rows}">
    <tr><td><c:out value="${ record.rollno}"/></td>
    <td><c:out value="${record.name}"/></td>
    <td><c:out value="${record.name}"/></td></tr>
    </c:forEach>
    
</body>
</html>