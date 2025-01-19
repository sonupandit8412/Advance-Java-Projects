package demo;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;



@WebServlet("/sample")
public class DemoServlet extends GenericServlet {
 
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		PrintWriter pw=response.getWriter();
	    pw.println("<html><body bgcolor=yello text=blue><h1>");
	    pw.println("Welcome to Annotation.......!");
	    pw.println("</h1></body></html>");
	}

}
