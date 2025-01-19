package Test;
import java.sql.*;
public class CreateTable {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			Statement stmt=con.createStatement();
			stmt.execute("create table Student(rollno number(10),name varchar2(10),Branch varchar2(10),marks number(10))");
			System.out.println("Table created sucessfully");
			
			
			
			//System.out.println("Record is inserted Sucessfully");
		}
        catch(Exception e) {
        	System.err.println(e);
        }
	}

}
