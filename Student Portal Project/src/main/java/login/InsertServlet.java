package login;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertServlet extends GenericServlet {
	Connection con;
	public void init(ServletConfig config) throws ServletException {
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
	con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	}
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		try {
			String s1=request.getParameter("Rollno");
			String s2=request.getParameter("Name");
			String s3=request.getParameter("Course");
			String s4=request.getParameter("Branch");
			String s5=request.getParameter("Email");
			String s6=request.getParameter("Pword");
			
			PreparedStatement pstmt=con.prepareStatement("Insert into stportal values(?,?,?,?,?,?)");
			
			pstmt.setString(1, s1);
			pstmt.setString(2, s2);
			pstmt.setString(3, s3);
			pstmt.setString(4, s4);
			pstmt.setString(5, s5);
			pstmt.setString(6, s6);
			
			
			pstmt.executeUpdate();
			PrintWriter pw=response.getWriter();
			pw.println("<html><body color=yellow text=green><center>");
			pw.println("<h1>Ragisterd Sucessfully</h>");
			pw.println("<h3>Login- <a href=login.html>click</a></h3>");
			pw.println("<h3>goto homepage- <a href=homepage.html>click</a><br></h3>");
			pw.println("</center></body></html>");
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}

}
