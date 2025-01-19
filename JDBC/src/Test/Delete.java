package Test;


import java.sql.*;
import java.util.Scanner;


public class Delete {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			Statement stmt=con.createStatement();
            
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter r1 row number");
			int r1=sc.nextInt();
			System.out.println("Enter r2 row number");
			int r2=sc.nextInt();
			System.out.println("Enter r3 row number");
			int r3=sc.nextInt();
			System.out.println("Enter r4 row number");
			int r4=sc.nextInt();
			stmt.executeUpdate("delete from student where rollno in ("+r1+","+r2+","+r3+","+r4+")");
			System.out.println("Record Deleteted Sucessfully");
			
			
			
} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
