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
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		try {
			String s1=request.getParameter("Name");
			String s2=request.getParameter("Pword");
			
			PreparedStatement pstmt=con.prepareStatement("select * from stportal where Name=? and password=?");
		    pstmt.setString(1,s1);
		    pstmt.setString(2, s2);
		    
		    ResultSet rs=pstmt.executeQuery();
		    PrintWriter pw=response.getWriter();
		    pw.println("<html><body bgcolor=yellow text=blue><h1>");
		    
		    if(rs.next()) {
		    	pw.println("Welcome "+s1);
		    	pw.println("<details >\r\n"
		    			+ "		<summary>Importent information</summary>\r\n"
		    			+ "		<h3><a>1> Tomorrow no class</a></h3>\r\n"
		    			+ "		<h3><a>2> 100% Assigment shuld be complete</a></h3>\r\n"
		    			+ "		<h3><a>3> Tomorrow unward Dealy class</a></h3>\r\n"
		    			+ "		<h3><a>4> 100% Job granty program</a></h3>\r\n"
		    			+ "		\r\n"
		    			+ "	<p>EditPlus is <mark>not free</mark> software. You may "
		    			+ "use this software for evaluation purposes without charge for a <mark>period of 30 days</mark>. If you use this software after the 30 day evaluation period, you must <mark>buy the license</mark>.</p>\r\n"
		    			+ "	<bdi>NIT Hyderabad</bdi> <br>	 \r\n"
		    			
		    			+ "	</details>");
		    	
		    	pw.println("<html></h1><h3><br><a href=homepage.html> >> goto home page</a></html>");
		    }
		    else {
		    	pw.println("Username/password invalid");
		    	pw.println("<html><h3><br><a href=homepage.html> >> goto home page</a></html>");
		    }
		    pw.println("</h3></body></html>");
		    
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	
	}

}
