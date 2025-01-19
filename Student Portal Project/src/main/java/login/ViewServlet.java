package login;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

public class ViewServlet extends HttpServlet {
	
	public RetriveDAO ob=null;
	
	public void init()throws ServletException{
		ob=new RetriveDAO();
		
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			                            throws ServletException, IOException {
	  PrintWriter pw=response.getWriter();
	pw.println("<html><body><h3>Roll &nbsp Name &nbsp Course &nbsp Branch &nbsp Email &nbsp password id</h3> </body></html>");
	  
	  response.setContentType("text/html");
	  
	  
	  try {
		  ResultSet rs= ob.retrive();
		  
		  if(rs==null) {
			  pw.println("Student not ablable..<br>");
			  RequestDispatcher rd=request.getRequestDispatcher("input.html");
		      rd.include(request, response);
		      
		  }
		  
		  
		  else {
			  while(rs.next()) {
				    
			  pw.println(rs.getInt(1)+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"+rs.getString(2)
			  +"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"+rs.getString(3)+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"
					  +rs.getString(4)+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"+rs.getString(5)+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"+rs.getString(6)+"<br>");
		  }
			  
			  RequestDispatcher rd=request.getRequestDispatcher("input.html");		  
			  rd.include(request, response);
		  }
		 
	  }
	  
		catch(Exception e) {
			e.printStackTrace();
			
	}
	}
}
