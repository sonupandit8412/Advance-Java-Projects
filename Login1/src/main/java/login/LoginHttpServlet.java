package login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginHttpServlet extends HttpServlet {
	Connection con;
	public void init(ServletConfig config)throws ServletException {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
		}
			catch(Exception e) {
			e.printStackTrace();
		}
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			String s1=request.getParameter("Uname");
			String s2=request.getParameter("Pword");
			PreparedStatement pstmt=con.prepareStatement("select*from info where uname=? and Pword=?");
			                                        
			pstmt.setString(1, s1);
			pstmt.setString(2, s2);
			ResultSet rs=pstmt.executeQuery();
			PrintWriter pw=response.getWriter();
			pw.println("<html><body bgcolor=yello text=blue><h1>");
			
			if(rs.next()) {
				response.sendRedirect("Welcome---->"+s1);
			}
			else {
				pw.println("Invalid Username/Password");
			}
			pw.println("</h1></body></html>");
		}
		catch(SQLException | IOException e) {
			System.err.println(e);
			
		}
		
	}

}
