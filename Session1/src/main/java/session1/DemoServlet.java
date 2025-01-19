package session1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;

public class DemoServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	   HttpSession hs=request.getSession();
	   String s=hs.getId();
	   long l1=hs.getCreationTime();
	   long l2=hs.getLastAccessedTime();
	   int i=hs.getMaxInactiveInterval();
	   
	   PrintWriter pw=response.getWriter();
	   pw.println("<html><body bgcolor=green text=yellow><h1>");
	   pw.println("Session id: "+s+"<br>");
	   pw.println("Creation Time: "+new Date(l1)+" "+l1+" "+"<br>");
	   pw.println("Last Access Time : "+new Date(l2)+" "+l2+" "+"<br>");
	   pw.println("Time interval: "+i+" Seconds<br>");
	   pw.println("</body></html>");
	}

}
