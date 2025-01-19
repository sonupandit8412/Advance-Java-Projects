package information;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class RetServlet extends GenericServlet {
    
	Connection con;
	public void init(ServletConfig config) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
		    System.out.println("Connect to Database");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}		
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
	   PrintWriter pw=response.getWriter();
	   pw.println("<html><body bgcolor=cyan  text=blue><center>");
	   try {
		   Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("Select*from student"+"<br>");
			ResultSetMetaData rm=rs.getMetaData();
			int n=rm.getColumnCount();
			
			for(int i=1; i<=n; i++) {
				System.out.print(rm.getColumnName(i)+"<br>");
			} 
			System.out.println();
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"<br>");
				System.out.print(rs.getString(2)+"<br>");
				System.out.print(rs.getString(3)+"<br>");
				System.out.println(rs.getInt(4)+"<br>");
			}
		}
	   catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	   pw.println("<h1><u>Welcome Connection Secussefully</u></h1>");
	   pw.println("<a href=ret>Retrive Data</a>");
	   pw.println("</center></body></html>");
		
	}
}
