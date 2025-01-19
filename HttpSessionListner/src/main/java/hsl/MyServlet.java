package hsl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


public class MyServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession hs=request.getSession();
		hs.setMaxInactiveInterval(60);
		int n=(int)hs.getAttribute("user");
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=green text=yellow ><h1>");
		pw.println("At present "+n+" user are accessing this servlet");
		pw.println("</h1></body></html>");
	}
}
