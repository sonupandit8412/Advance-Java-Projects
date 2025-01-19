package demo;

import java.io.*;
import java.time.LocalTime;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

/**
 * Servlet implementation class TimeServlet
 */
public class TimeServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public TimeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		LocalTime lt=LocalTime.now();
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=red text=blue><h1>");
		pw.println(lt.getHour()+":"+lt.getMinute()+":"+lt.getSecond());
		pw.println("</h1></body></html>");
	}

}
