package jdbc;
import java.sql.*;
import java.sql.DriverManager;

public class DemoD1 {

	public static void main(String[] args) {
		try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:oci8@xe","System","tiger");
		System.out.println("Connection Establised Is Sucessfully");
		}
		catch(Exception e) {
			System.err.println(e);
		}
	}

}
