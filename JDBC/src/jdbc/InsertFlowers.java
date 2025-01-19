package jdbc;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
public class InsertFlowers {

	public static void main(String[] args) {
		try{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
			PreparedStatement pstmt=con.prepareStatement("insert into images values(?,?)");
            pstmt.setString(1,args[0]);
			FileInputStream fis=new FileInputStream(args[1]);
			pstmt.setBinaryStream(2,fis,fis.available());
			pstmt.executeUpdate();
			System.out.println("one image inserted sucessfully");
		}
		catch(IOException | NumberFormatException | ClassNotFoundException | SQLException e){
			e.printStackTrace();
		}
	}

}
