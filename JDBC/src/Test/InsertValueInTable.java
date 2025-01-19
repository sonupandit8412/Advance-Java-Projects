package Test;

import java.sql.*;
import java.util.Scanner;

public class InsertValueInTable {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","MYDB","MYDB123");
			
			
			PreparedStatement pstmt=con.prepareStatement("insert into Student values(?,?,?,?)");
			
			Scanner sc=new Scanner(System.in);
			
			System.out.println("Enter Rollno");
			pstmt.setInt(1,Integer.parseInt(sc.nextLine()));
			
			
			System.out.println("Enter Student name");
			pstmt.setString(2, sc.nextLine());
			
			System.out.println("Enter Student Branch");
			pstmt.setString(3, sc.nextLine());
			
			System.out.println("Enter Student marks");
			pstmt.setInt(4,Integer.parseInt(sc.nextLine()));//sc.nextLine()
			pstmt.executeUpdate();
			

			System.out.println("Record is inserted Sucessfully"+"\n");
			
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select*from student order by rollno");
			
			ResultSetMetaData rm=rs.getMetaData();
			int n=rm.getColumnCount();
			
			for(int i=1; i<=n; i++) {
				System.out.print(rm.getColumnName(i)+"\t");
			}
			System.out.println();
			
			
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"\t");
				System.out.print(rs.getString(2)+"\t");
				System.out.print(rs.getString(3)+"\t");
				System.out.println(rs.getInt(4)+"\t");
			}
		}
        catch(Exception e) {
        	System.err.println(e);
        }
	}
}
