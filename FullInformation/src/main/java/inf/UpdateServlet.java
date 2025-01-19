package inf;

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


public class UpdateServlet extends GenericServlet {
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
			String s1=request.getParameter("Name");
			String s2=request.getParameter("Rollno");
			
//			String s1=request.getParameter("Rollno");
//			String s2=request.getParameter("Name");
			
//			String s3=request.getParameter("Branch");
//			String s4=request.getParameter("Marks");


     		PreparedStatement pstmt=con.prepareStatement("update student set name=? where rollno=?");
//			PreparedStatement pstmt=con.prepareStatement("update student set name=? where marks=?");
//			PreparedStatement pstmt=con.prepareStatement("update student set branch=? where marks=?");
			pstmt.setString(1, s1);
			pstmt.setString(2, s2);
//			pstmt.setString(3, s3);
//			pstmt.setString(4, s4);
			pstmt.executeUpdate();
			PrintWriter pw=response.getWriter();
			pw.println("<html><body color=yellow text=green><center>");
			pw.println("<h1>You Record updated Sucessfully</h><br>");
			pw.println("<a href=update.html>update</a></br>");
			pw.println("<a href=view>viewStudentServlet</a><br>");
			pw.println("</center></body></html>");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
