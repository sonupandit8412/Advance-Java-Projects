package com.nit.student;

import java.sql.*;
import java.util.Scanner;

public class UpdateValue {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			Statement stmt=con.createStatement();
			
			Scanner sc=new Scanner(System.in);
			System.out.println("rollno");
			int r=sc.nextInt();
			sc.nextLine();
			System.out.println("new name");
			String n=sc.nextLine();
			
			PreparedStatement pstmt=con.prepareStatement("update student1 set name='"+n+"' where rollno="+r);
		    pstmt.executeUpdate();
			System.out.println("Value updated sucessfully");
		
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
