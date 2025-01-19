package jdbc;

import java.sql.*;

public class EetriveData3 {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "system", "tiger");
			Statement stmt = con.createStatement();
			System.out.println("table joined by foregen key"+"\n");
			ResultSet rs=stmt.executeQuery(" SELECT*FROM PARENT P,CHILD C WHERE P.EID=C.EID");
			ResultSetMetaData rm=rs.getMetaData();
			
			int n=rm.getColumnCount();
			for(int i=1; i<=n; i++) {
				System.out.print(rm.getColumnName(i)+"\t");
			}
			
			System.out.println();
			
			while(rs.next()) {
				for(int i=1; i<=n; i++) {
					System.out.print(rs.getString(i)+"\t");
				}
				System.out.println();
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
