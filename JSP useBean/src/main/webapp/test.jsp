<!DOCTYPE html>
<html> 
<body bgcolor=yellow text=blue>
<h1>
 <jsp:useBean id="mb" class="demo.MassageBean"/>
   <jsp:setProperty name="mb" property="massage" value="Welcome"/>
   <jsp:getProperty name="mb" property="massage"/>
 </h1>
</body>
</html>