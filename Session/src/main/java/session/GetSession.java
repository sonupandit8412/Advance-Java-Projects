package session;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


public class GetSession extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession hs=request.getSession();
		String s1=(String)hs.getAttribute("book1");
		String s2=(String)hs.getAttribute("book2");
		String s3=(String)hs.getAttribute("book3");
		
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=cyan text=blue>");
		pw.println("<h1><u>Select Books</u></h1>");
		
		if(s1!=null) {
			pw.println(s1+"<br>");
		}
		if(s2!=null) {
			pw.println(s2+"<br>");
		}
		if(s3!=null) {
			pw.println(s3+"<br>");
		}
		pw.println("<br><br><h2><a href=books.html>Go to main page</a></h2>");
		pw.println("</body></html>");
	}

}
