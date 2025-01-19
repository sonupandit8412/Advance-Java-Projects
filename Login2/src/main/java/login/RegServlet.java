package login;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
//import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class RegServlet extends GenericServlet {
	
    Connection con;
	public void init(ServletConfig config) throws ServletException {
		try {
			String s1=config.getInitParameter("driver");
			   String s2=config.getInitParameter("url");
			   String s3=config.getInitParameter("username");
			   String s4=config.getInitParameter("password");
			   
			   Class.forName(s1);
			   con=DriverManager.getConnection(s2,s3,s4);
			   System.out.println("coonection suuccesfull");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
try {
	String s1=request.getParameter("Fname");
	String s2=request.getParameter("Lname");
	String s3=request.getParameter("Uname");
	String s4=request.getParameter("Pword");
	
	PreparedStatement pstmt=con.prepareStatement("Insert into info values(?,?,?,?)");
	pstmt.setString(1, s1);
	pstmt.setString(2, s2);
	pstmt.setString(3, s3);
	pstmt.setString(4, s4);
	pstmt.executeUpdate();
			
			PrintWriter pw=response.getWriter();
			pw.println("<html><body color=yellow text=green><center>");
			pw.println("<h1>You Reisterd Sucessfully</h1>");
			pw.println("<a href=login.html>login</a>");
			pw.println("</center></body></html>");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
}
