package jdbc;

import java.sql.*;

public class UpdateRow {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
			Statement stmt=con.createStatement();
			stmt.executeUpdate("update emp set sal=250 where eid=2");// SELECT*FROM PARENT ,CHILD;
			System.out.println("One row updated");
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
        
	}

}
