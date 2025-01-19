package com.nit.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class BulkDeleteUpdate {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter strat to r1");
			int r1=sc.nextInt();
			System.out.println("Enter to end t2 ");
			int r2=sc.nextInt();
			PreparedStatement pstmt=con.prepareStatement("Delete from student1 where rollno>="+r1+" and rollno<="+r2);
			pstmt.executeUpdate();
			System.out.println(" Sucessfully Deleted value "+r1+" to "+r2);
			
//			System.out.println("Enter the que Value");
//			String que=sc.nextLine();
//			PreparedStatement pstmt=con.prepareStatement(que);
//			pstmt.executeUpdate();
//			System.out.println("Value sucessfully updated/deleted/inserted");
			
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select*from student1");
			
			ResultSetMetaData rm=rs.getMetaData();
			int n=rm.getColumnCount();
			
			for(int i=1; i<=n; i++) {
				System.out.print(rm.getColumnName(i)+"\t");
			}
			System.out.println();
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"\t");
				System.out.print(rs.getString(2)+"\t");
				System.out.println(rs.getInt(3)+"\t");
			}
			
			//insert into student1 values(1,'sonu',89)
			//delete from student1 where rollno in (5,1,2)
			//insert into student1 values(&rollno,'&name',&marks)
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
