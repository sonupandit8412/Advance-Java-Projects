package mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DemoConnectMysql {

	public static void main(String[] args) {
            try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection  con=DriverManager.getConnection("jdbc:mysql://localhost:3306/student","root","root");
				System.out.println("Connection establised sucessfully");
				Statement stmt=con.createStatement();
				stmt.executeUpdate("insert into student values(108,'monna',46)");
				System.out.println("Value inserted sucessfully");
				
				
				
				
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

}
