<!DOCTYPE html>
<html>
<body  text=red>
    <%Cookie c=new Cookie("massage","welcome");
       response.addCookie(c);%>
       
    <%Cookie [] c1=request.getCookies();
          for(Cookie c2:c1){
        	  out.println(c2.getValue());
          }    
   %>   
   <%-- ${Cookie["masage"].value} --%>
</body>
</html>