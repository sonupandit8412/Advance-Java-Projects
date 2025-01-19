package hff;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class SetFields extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, 
			   HttpServletResponse response) throws ServletException, 
	                                                      IOException {
        String s1=request.getParameter("book1");
        String s2=request.getParameter("book2");
        String s3=request.getParameter("book3");
        
        PrintWriter pw=response.getWriter();
        pw.println("<html><body bgcolor=yellow text=red><center>");
        pw.println("<form action=get>");
        pw.println("<h1>Books Name</h1><br>");
        pw.println("<input type=hidden name=book1 value="+s1+">");
        pw.println("<input type=hidden name=book2 value="+s2+">");
        pw.println("<input type=hidden name=book3 value="+s3+">");
        pw.println("<input type=submit value=next>");
        pw.println("</form></center></body></html>");
	
	}

}
