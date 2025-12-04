package Practice;

import java.sql.DriverManager;

public class insert {

	public static void main(String[] args) {
		try
		{
			//class.forName ("com.mysql.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/StudentTable";
			String userName="root";
			String password="pratuu";
			java.sql.Connection con=DriverManager.getConnection(url,userName,password);
			
			java.sql.Statement s1=con.createStatement();
			
			String query="insert into Student values(5,'Anna',22,12)";
			s1.execute(query);
			System.out.println(" insert values successfully");
			con.close();
			

		}
		catch (Exception e)
		
		{
			e.printStackTrace();
		}
			
	}
}
	
	


