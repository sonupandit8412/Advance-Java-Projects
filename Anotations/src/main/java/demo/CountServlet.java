package demo;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/count")
public class CountServlet extends GenericServlet {
	
    int count=0;
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		count++;
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=yello text=green><h1>");
		pw.println("This page has been accessed"+count+"time");
		pw.println("</h1></body></html>");
	}

}
