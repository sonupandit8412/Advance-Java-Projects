package jdbc;
import java.sql.*;
public class CreateTable {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
		    Statement stmt=con.createStatement();
		    stmt.execute("create table emp(eid number(10), name varchar2(10), sal number(10))");
		    System.out.println("Table created sucessfully");
		}
		catch(Exception e) {
			System.err.println(e);
		}

	}

}
