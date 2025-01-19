package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertValue {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
			Statement stmt=con.createStatement();
			stmt.executeUpdate("insert into emp values(1,'aaa',100)");
			stmt.executeUpdate("insert into emp values(2,'bbb',200)");
			stmt.executeUpdate("insert into emp values(3,'ccc',300)");
			stmt.executeUpdate("insert into emp values(4,'ddd',400)");
			stmt.executeUpdate("insert into emp values(5,'eee',500)");
			System.out.println("Value inserted sucessfully");
		}
        catch(Exception e) {
        	System.err.println(e);
        }
	}

}
