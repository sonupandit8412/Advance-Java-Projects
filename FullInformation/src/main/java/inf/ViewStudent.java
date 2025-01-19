package inf;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

public class ViewStudent extends HttpServlet {
	
	public RetriveDAO ob=null;
	
	public void init()throws ServletException{
		ob=new RetriveDAO();
		
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			                            throws ServletException, IOException {
	  PrintWriter pw=response.getWriter();
	pw.println("<html><body>Roll &nbsp&nbsp Name &nbsp&nbsp Branch &nbsp&nbsp Marks</html></body><br>");
	  
	  response.setContentType("text/html");
	  
	  
	  try {
		  ResultSet rs= ob.retrive();
		  
		  if(rs==null) {
			  pw.println("Studenr not ablable..<br>");
			  RequestDispatcher rd=request.getRequestDispatcher("input.html");
		      rd.include(request, response);
		      
		  }
		  
		  
		  else {
			  while(rs.next()) {
				    
			  pw.println(rs.getInt(1)+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"+rs.getString(2)
			  +"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"+rs.getString(3)+"&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp"
					  +rs.getInt(4)+"<br>");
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
