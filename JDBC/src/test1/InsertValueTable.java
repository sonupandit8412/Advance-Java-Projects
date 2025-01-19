package test1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertValueTable {

	public static void main(String[] args) {
	
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB");
	        Statement stmt=con.createStatement();
	        
	        ResultSet rs=stmt.executeQuery("select*from student1");
	        
	        while(rs.next()) {
	        	System.out.print(rs.getInt(1)+"\t");
	        	System.out.print(rs.getString(2)+"\t");
	        	System.out.println(rs.getInt(3));
	        }
			
			
			
//			System.out.println("Connection establised sucessfully");
	        
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
