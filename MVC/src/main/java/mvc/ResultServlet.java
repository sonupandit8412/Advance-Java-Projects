package mvc;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


public class ResultServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	      String s=request.getParameter("hno");
	      int h=Integer.parseInt(s);
//	      ResultDAO rdao=new ResultDAO();
//	      Result r=rdao.getResult(h);
//	      request.setAttribute("result", r);
	      RequestDispatcher rd=request.getRequestDispatcher("/result.jsp");
	      rd.forward(request, response);
	}

}
