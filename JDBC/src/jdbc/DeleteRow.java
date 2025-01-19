package jdbc;


import java.sql.*;
import java.sql.DriverManager;

public class DeleteRow {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "system","tiger");
			Statement stmt=con.createStatement();
			stmt.executeUpdate("delete from EMP where eid=1");
			System.out.println("One record deleted Sucessfully");
			 
		} catch (ClassNotFoundException | SQLException e){
			e.printStackTrace();
		}
		

	}

}
