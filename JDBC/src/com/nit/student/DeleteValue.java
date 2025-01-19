package com.nit.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteValue {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			
			Scanner sc=new Scanner(System.in);
//			System.out.println("Rollno");
//			int r=sc.nextInt();
//			PreparedStatement pstmt=con.prepareStatement("delete from student1 where rollno="+r);
			
			System.out.println("Enter r1");
			int r1=sc.nextInt();
			System.out.println("Enter r2");
			int r2=sc.nextInt();
			System.out.println("Enter r3");
			int r3=sc.nextInt();
			System.out.println("Enter r4");
			int r4=sc.nextInt();
			
			PreparedStatement pstmt=con.prepareStatement("delete from student1 where rollno in("+r1+","+r2+","+r3+","+r4+")");
			pstmt.executeUpdate();
			System.out.println("Value deleted sucessfully");
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
