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
			String s3=request.getParameter("Branch");
			String s4=request.getParameter("Marks");
			
			PreparedStatement pstmt=con.prepareStatement("Insert into student values(?,?,?,?)");
			
			pstmt.setString(1, s1);
			pstmt.setString(2, s2);
			pstmt.setString(3, s3);
			pstmt.setString(4, s4);
			pstmt.executeUpdate();
			PrintWriter pw=response.getWriter();
			pw.println("<html><body color=yellow text=green><center>");
			pw.println("<h1>information Stored</h>");
			pw.println("<h3>Insert more values - <a href=view>click</a></h3>");
			pw.println("<h2>view Table- <a href=view> click</a><br></h2>");
			pw.println("</center></body></html>");
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}

}
