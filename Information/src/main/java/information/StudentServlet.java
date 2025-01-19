package information;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentServlet extends GenericServlet {
	
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		RetServlet rt=new RetServlet();
		
		PrintWriter pw=response.getWriter();
		pw.println("<html><body color=yellow text=green><center>");
		pw.println("<h1>Update Values--></h>");
		pw.println("<a href=update.html>update</a></br>");
		pw.println("<body text=red >Insert Value-->");
		pw.println("<a href=info.html>info</a></br>");
		pw.println(rt);
		pw.println("<h1>Deleted Value</h>");
		pw.println("<a href=delete.html>delete</a></br>");
		pw.println("</center></body></html>");
		
	}
}
