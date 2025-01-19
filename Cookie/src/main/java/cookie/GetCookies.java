package cookie;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class GetCookies extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Cookie []c=request.getCookies();
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=red text=yello>");
		pw.println("<h1><u>Select Books</u1></h1>");
		
		for(Cookie c2:c) {
			pw.println(c2.getValue()+"<br>");
		}
		pw.println("</body></html>");
	}

}
