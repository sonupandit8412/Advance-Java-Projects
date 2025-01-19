package Test;

import java.sql.*;
import java.util.Scanner;
public class EditUpdate {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			Statement stmt=con.createStatement();
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the query");
			
	//		stmt.executeUpdate(sc.nextLine());
			//delete from student where rollno in (9,10,4)
			
			
//			System.out.println("One record Edit/Updated");
		
			
//			stmt.executeUpdate("delete from student where rollno=1");
			
		//stmt.executeUpdate("delete from student where (rollno,name) in ((15,'new1'),(16,'new2'),(17,'new3'))");
//	    stmt.executeUpdate("insert into student where (rollno,name,marks) in values((15,'new1',100),(16,'new2',85),(17,'new3',96))");
		//System.out.println("One record Deleted");
//			
			
			
			
			
			//stmt.executeUpdate(sc.nextLine());
			//stmt.executeUpdate("insert into student values(16,'new2',64)");
//			stmt.executeUpdate("insert into student values(17,'new3',65)");
//			stmt.executeUpdate("insert into student values(10,'ddd',78)");
//			System.out.println("value added sucessfully");
			
			
			 //stmt.executeUpdate("insert into student values(7,'xxx',96),(30,'xhh',90)");
			
			}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}

}
