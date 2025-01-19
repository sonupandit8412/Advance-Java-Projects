package com.nit.student;

import java.sql.*;
import java.util.Scanner;


public class InsertValue {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB");
			PreparedStatement pstmt=con.prepareStatement("insert into Student1 values(?,?,?)");
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter the roll Number");
			pstmt.setInt(1, Integer.parseInt(sc.nextLine()));
			System.out.println("Enter the  Name");
			pstmt.setString(2, sc.nextLine());
			System.out.println("Enter the  Marks");
			pstmt.setInt(3, Integer.parseInt(sc.nextLine()));
			
			pstmt.executeUpdate();
			System.out.println("Value inserted Sucessfully");
			
		
			
		} catch (NumberFormatException | ClassNotFoundException | SQLException e) {
			 
			e.printStackTrace();
		}
	}

}
