<% String s=request.getParameter("operation");
  if(s.equals("addition")){ %>
  <jsp:forward page="add.jsp" />
  <%} else if(s.equals("substrection")){ %>
  <jsp:forward page="sub.jsp"/>
  <%} else if(s.equals("multiplication")){ %>
  <jsp:forward page="mul.jsp"/>
  <%} else if(s.equals("Rectangle")){ %>
  <jsp:forward page="rect.jsp"/>
  <%} else if(s.equals("Triangle")){ %>
  <jsp:forward page="treangle.jsp"/>
  <%} else if(s.equals("Square")){ %>
  <jsp:forward page="squ.jsp"/>
   <%} else if(s.equals("Circle")){ %>
  <jsp:forward page="Circle.jsp"/>
   <%} else if(s.equals("cube")){ %>
  <jsp:forward page="cube.jsp"/>
   <%} else if(s.equals("cuboid")){ %>
  <jsp:forward page="cuboid.jsp"/>
   <%} else if(s.equals("viewAll")){ %>
  <jsp:forward page="cylinder.jsp"/>
  <%} else {%>
  <jsp:forward page="div.jsp"/>
  <%}%>