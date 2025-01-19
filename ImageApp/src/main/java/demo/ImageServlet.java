package demo;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * Servlet implementation class ImageServlet
 */
public class ImageServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    
    public ImageServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		FileInputStream fis=new FileInputStream("E:\\rose.jpg");
		int n=fis.available();
		byte[] b=new byte[n];
		fis.read(b);
		ServletOutputStream sos=response.getOutputStream();
		sos.write(b);
		
		
	}

}
