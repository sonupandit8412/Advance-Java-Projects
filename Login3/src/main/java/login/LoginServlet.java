package login;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;
import java.sql.*;

/**
 * Servlet implementation class LoginServlet
 */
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
	    pw.println("<html><body bgcolor=yello text=blue><h1>");
	    
	    if(rs.next()) {
	    	RequestDispatcher rd=request.getRequestDispatcher("/welcone");
	    	rd.forward(request,response);
	    }
	    else {
	    	pw.println("Username/password invalid");
	    	RequestDispatcher rd=request.getRequestDispatcher("/login.html");
	    	rd.include(request, response);
	    }
	    pw.println("</h1></body></html>");
	} 
	catch (SQLException e) {
		
		e.printStackTrace();
	}
	}
}
