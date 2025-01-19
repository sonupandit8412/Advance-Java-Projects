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
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeleteServlet extends GenericServlet {
	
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
			//String s2=request.getParameter("Name");
				
			PreparedStatement pstmt=con.prepareStatement("delete from Stportal where rollno=?");
			pstmt.setString(1, s1);
			//pstmt.setString(2, s2);
			
			pstmt.executeUpdate();
			PrintWriter pw=response.getWriter();
			pw.println("<html><body color=yellow text=green><center></body>");
			pw.println("<h1>You Record Deleted Sucessfully</h><br>");
			pw.println("<a href=delete.html>Delete more</a><br>");
			pw.println("<a href=ViewTable.jsp>view table</a>");
			
			pw.println("</center></html>");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
