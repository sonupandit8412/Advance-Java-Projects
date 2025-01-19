package filter;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class WelcomeServlet extends HttpServlet {
       
   
	public void dopost(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
		String s=request.getParameter("Uname");
		PrintWriter pw=response.getWriter();
	    pw.println("<html><body bgcilor=cyan text=green><h1>");
	    pw.println("Welcome  "+s);
	    pw.println("</h1></body></html>");
	}

}
