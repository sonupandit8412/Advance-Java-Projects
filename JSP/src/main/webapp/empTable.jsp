<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Emp Table</title>
</head>
<body bgcolor=yellow >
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
     Statement stmt=con.createStatement();
 	ResultSet rs=stmt.executeQuery("SELECT*FROM emp");
     
     while(rs.next()){
    	 out.println("<tr><td>"+rs.getLong("EMPNO")+"</td>");
    	 out.println("<td>"+rs.getString("ENAME")+"</td>");
    	 out.println("<td>"+rs.getString("JOB")+"</td>");
    	 out.println("<td>"+rs.getLong("MGR")+"</td>");
    	 out.println("<td>"+rs.getDate("HIREDATE")+"</TD>");
    	 out.println("<td>"+rs.getDouble("SAL")+"</td>");
    	 out.println("<td>"+rs.getLong("COMM")+"</TD>");
    	 out.println("<td>"+rs.getInt("DEPTNO")+"</TD>");
    	 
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
     
</body>
</html>








