package session;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


public class UrlReWriting extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	   String s1=request.getParameter("book1");
	   String s2=request.getParameter("book2");
	   String s3=request.getParameter("book3");
	   
	   HttpSession hs=request.getSession();
	   hs.setAttribute("book1",s1);
	   hs.setAttribute("book2",s2);
	   hs.setAttribute("book3",s3);
	   
	   PrintWriter pw=response.getWriter();
	   pw.println("<html><body bgcolor=cyan text=blue><center>");
	   pw.println("<h1>Your Book are added to cart By Url</h1>");
	   String s=response.encodeUrl("get");
	   pw.println("<a href="+s+">Next</a>");
	   pw.println("</body></html>");
	}

}
