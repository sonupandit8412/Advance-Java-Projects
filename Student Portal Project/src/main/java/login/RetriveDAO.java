package login;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class RetriveDAO  {
    public ResultSet rs=null;
    public ResultSet retrive() {
    
    		try {
				Connection con=DBConnection.getCon();
				PreparedStatement pstmt=con.prepareStatement("SELECT*FROM STPORTAL order by rollno");
				rs=pstmt.executeQuery();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    	   
    	return rs;
    }
   

}
