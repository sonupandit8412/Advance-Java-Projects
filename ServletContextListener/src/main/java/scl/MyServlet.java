package scl;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;


public class MyServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext sc=getServletContext();
	    Connection con=(Connection)sc.getAttribute("orcl");
	    PrintWriter pw=response.getWriter();
	    pw.println("<html><body bgcolor=green text=yello><h1>");
	    pw.println("Connection object obtained Sucessfully");
	    pw.println("</h1></body></html>");
	    
	}
}
