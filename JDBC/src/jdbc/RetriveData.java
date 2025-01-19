package jdbc;

import java.sql.*;
import java.sql.DriverManager;

public class RetriveData {

	public static void main(String[] args) {
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("Select*from emp");
			ResultSetMetaData rm=rs.getMetaData();
			int n=rm.getColumnCount();
			
			for(int i=1; i<=n; i++) {
				System.out.print(rm.getColumnName(i)+"\t");
			} 
			System.out.println();
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"\t");
				System.out.print(rs.getString(2)+"\t");
				System.out.println(rs.getInt(3));
			}
		}
        catch(Exception e){
        	System.err.println(e);
        } 
		
	}
	
}
