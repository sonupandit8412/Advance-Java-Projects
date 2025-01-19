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


public class LoginServlet extends GenericServlet {
	

	Connection con;
	public void init(ServletConfig config) throws ServletException {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		try {
			String s1=request.getParameter("Uname");
			String s2=request.getParameter("Pword");
			
			PreparedStatement pstmt=con.prepareStatement("select * from info where Uname=? and Pword=?");
		    pstmt.setString(1,s1);
		    pstmt.setString(2, s2);
		    
		    ResultSet rs=pstmt.executeQuery();
		    PrintWriter pw=response.getWriter();
		    pw.println("<html><body bgcolor=yellow text=blue><h1>");
		    
		    if(rs.next()) {
		    	pw.println("Welcome "+s1);
		    	pw.println("<html><a href=reg.html>Ragisterd Here</a></html>");
		    }
		    else {
		    	pw.println("Username/password invalid");
		    }
		    pw.println("</h1></body></html>");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	
	}

}
