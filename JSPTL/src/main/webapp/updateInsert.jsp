<!DOCTYPE html>
<html>
<body>
    <h1>
      <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
      <%@taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
      <sql:setDataSource var="con"
       driver="oracle.jdbc.driver.OracleDriver"
       url="jdbc:oracle:thin:@localhost:1521:orcl"
       user="MYDB"   password="MYDB123"
       <C:out value="connection Establised Sucessfully"/>
       <c:update datasource="${con}"
       sql="insert into stydent values(2,'sonu',93)"/>
       <c:out value="one recorde inserted sucessfully"/>
      />
    </h1>
</body>
</html>