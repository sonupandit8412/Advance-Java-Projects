package filter;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpFilter;


public class LoginFilter extends HttpFilter{
       Connection con;
    
      
       public void init(FilterConfig fConfig) throws ServletException {
   		try {
   			Class.forName("oracle.jdbc.driver.OracleDriver");
   			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
   			} catch (ClassNotFoundException | SQLException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
   		
   	}
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		try {
			String s1=request.getParameter("Uname");
			String s2=request.getParameter("Pword");
			
			PreparedStatement pstmt=con.prepareStatement("select*from info where Uname=? and Pword=?");
			pstmt.setString(1, s1);
			pstmt.setString(2, s2);
			ResultSet rs=pstmt.executeQuery();
			
			if(rs.next()) {
				chain.doFilter(request, response);
			}
			else {
				PrintWriter pw=response.getWriter();
				pw.println("<html><body bgcolor=yellow text=red>");
				pw.println("Invalid username/password");
				pw.println("</h1></body></html>");
			}
		} 
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	 public void distroy() {
	   		try {
	   			con.close();
	   		} catch (SQLException e) {
	   			// TODO Auto-generated catch block
	   			e.printStackTrace();
	   		}
	   	}
}
