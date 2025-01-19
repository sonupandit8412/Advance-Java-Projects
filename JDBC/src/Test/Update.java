package Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Update {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			Statement stmt=con.createStatement();
			
//			PreparedStatement pstmt=con.prepareStatement("update student set marks=(case when rollno=1 then 75 when rollno=2 then 80 when rollno=3 then 86 when rollno=4 then 55 end)update student set marks=(case when rollno=1 then 75 when rollno=2 then 80 when rollno=3 then 86 when rollno=4 then 55 end)update student set marks=(case when rollno=1 then 75 when rollno=2 then 80 when rollno=3 then 86 when rollno=4 then 55 end)");
//			pstmt.executeUpdate();
			
			int roll;
			String names;
			Scanner sc=new Scanner(System.in);
		
		System.out.println("Name");
		names=sc.nextLine();
		System.out.println("roll number");
		roll=sc.nextInt();   
		PreparedStatement pstmt1=con.prepareStatement("update student set name='" +names+"'where rollno="+roll);
		pstmt1.executeUpdate();
		
//		System.out.println("Name");
//		names=sc.nextLine();
//		sc.nextLine();
//		System.out.println("roll number");
//		roll=sc.nextInt();
//		PreparedStatement pstmt2=con.prepareStatement("update student set name="+names+"where rollno="+roll);
//		pstmt2.executeUpdate();
//		
//		System.out.println("Name");
//		names=sc.nextLine();
//		sc.nextLine();
//		System.out.println("roll number");
//		roll=sc.nextInt();
//		PreparedStatement pstmt3=con.prepareStatement("update student set name="+names+"where rollno="+roll);
//		pstmt3.executeUpdate();
//		
//		System.out.println("Name");
//		names=sc.nextLine();
//		sc.nextLine();
//		System.out.println("roll number");
//		roll=sc.nextInt();
//		sc.nextLine();
//		PreparedStatement pstmt4=con.prepareStatement("update student set name="+names+"where rollno="+roll);
//		pstmt4.executeUpdate();
//		
		
//	//	System.out.println("updated sucessfully");
		
		
		//===========================================
		//stmt.executeUpdate("update student set marks=(case when rollno=1 then 75 when rollno=2 then 80 when rollno=3 then 86 when rollno=4 then 55 end)update student set marks=(case when rollno=1 then 75 when rollno=2 then 80 when rollno=3 then 86 when rollno=4 then 55 end)update student set marks=(case when rollno=1 then 75 when rollno=2 then 80 when rollno=3 then 86 when rollno=4 then 55 end)");
		
		System.out.println("updated sucessfully");
		
		
		
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
	}

}
