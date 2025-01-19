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
		hs.setMaxInactiveInterval(10);
		int count = 0;
		count++;
		int n=(Integer)hs.getAttribute("user");
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=green text=yello ><h1>");
		pw.println("At Present "+n+"User are assending this server");
		pw.println("</h1></body></html>");
	}

}
