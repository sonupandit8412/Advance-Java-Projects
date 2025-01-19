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


public class WelcomeServlet extends GenericServlet {
	
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		String s=request.getParameter("Uname");
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=cyan text=red><h1>");
		pw.println("Welcome-->  "+s);
		pw.println("<h1></body></html>");
	}

}
