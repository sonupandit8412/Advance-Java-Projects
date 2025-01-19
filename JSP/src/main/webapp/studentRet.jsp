<html>
<body bgcolor=yellow text=blue>
  <table border=10>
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
  String s1=request.getParameter("Rollno");
	PreparedStatement pstmt=con.prepareStatement("delete from student where rollno=?");
  pstmt.setString(1,s1);

	pstmt.executeQuery();
	
	 Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery("SELECT*FROM student");
		out.println("<h2>One record deleted-> "+s1+"</h2>");
  while(rs.next()){
	  
	  out.println("<tr><td>"+rs.getInt("rollno")+"</td>");
	  out.println("<td>"+rs.getString("name")+"</td>");
	  out.println("<td>"+rs.getString("branch")+"</td>");
	  out.println("<td>"+rs.getInt("marks")+"</td></tr>");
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
 </table> 
</body>
</html>