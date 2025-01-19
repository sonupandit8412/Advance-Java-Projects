<!DOCTYPE html>
<html>
<body>
  <%-- <jsp:plugin type="applet" code="MyApplet" width="400" height="400"/> --%>
    <jsp:params>
    <jsp:params name="massage" value="welcome"/>
    </jsp:params>
    <jsp:fallback>
      unable to load an applet
    </jsp:fallback>  
</body>
</html>