package mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionMySql {

	public static void main(String[] args) throws ClassNotFoundException {
		 Connection con = null;
		    String url = "jdbc:mysql://localhost:3306/student";
		    String username = "root";
		    String password = "root";

		    try {
		      Class.forName("com.mysql.cj.jdbc.Driver");
		      con = DriverManager.getConnection(url, username, password);

		      System.out.println("Connection establised sucessfully");
		      Statement stmt=con.createStatement();
		      ResultSet rs=stmt.executeQuery(" SELECT*FROM student");
				ResultSetMetaData rm=rs.getMetaData();
				
				int n=rm.getColumnCount();
				for(int i=1; i<=n; i++) {
					System.out.print(rm.getColumnName(i)+"\t");
				}
				
				System.out.println();
				
				while(rs.next()) {
					for(int i=1; i<=n; i++) {
						System.out.print(rs.getString(i)+"\t");
					}
					System.out.println();
				}
		      
		    } catch (SQLException ex) {
		        throw new Error("Error ", ex);
		    } finally {
		      try {
		        if (con != null) {
		            con.close();
		        }
		      } catch (SQLException ex) {
		          System.out.println(ex.getMessage());
		      }
	}
	}
}
