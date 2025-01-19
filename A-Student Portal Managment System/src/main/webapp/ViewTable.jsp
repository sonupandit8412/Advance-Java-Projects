<html>
<body bgcolor=yellow text=blue>
  <table border=5 >
  <%@page import="java.sql.*" %>
<%!
  Connection con;
    public void jspInit(){
	try{
     Class.forName("oracle.jdbc.driver.OracleDriver");
     con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
	}catch(Exception e){
		System.err.println(e);
	}
	}
%>  
  <% 
  Statement stmt=con.createStatement();
	ResultSet rs=stmt.executeQuery("SELECT*FROM Stportal ");
	out.println("<tr><td>Roll Number</td><td>Name</td><td>Course</td><td>Branch</td><td>Email I'd</td><td>Password</td></tr>");
  while(rs.next()){
	  out.println("<tr><td>"+rs.getInt("rollno")+"</td>");
	  out.println("<td>"+rs.getString("name")+"</td>");
	  out.println("<td>"+rs.getString("course")+"</td>");
	  out.println("<td>"+rs.getString("branch")+"</td>");
	  out.println("<td>"+rs.getString("Email")+"</td>");
	  out.println("<td>"+rs.getString("password")+"</td></tr>");
  }
  
  %>
  <%!
  public void jspDistroy(){
	  try{
		  con.close();
	  }catch(Exception e){
		  System.err.println(e);
	  }
  }
  %>
  <%
     out.println("<h3><a href=delete.html>Delete Record</a><br>");
     out.println("<a href=register.html>Add Record</a><br>");
     out.println("<a href=update.html>Update Record</a><h3><br>");
     
  %>
 </table> 
</body>
</html>