package jdbc;

import java.sql.*;

public class Demo2 {

	public static void main(String[] args)
	{
		RetriveData rt=new RetriveData();
		System.out.println(rt);
		try{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
			System.out.println("Connection Established Sucessfully");
			System.out.println(4+5);
		}
		catch(Exception e){
			System.err.println(e);
		}
	}
}

