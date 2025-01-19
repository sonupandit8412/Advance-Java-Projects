package filter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class DisplayServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext sc=request.getServletContext();
		int n=(Integer) sc.getAttribute("views");
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=red text=green><h1>");
		pw.println("home page executed "+n+" times");
		pw.println("</h1></body></html>");
	}

}
