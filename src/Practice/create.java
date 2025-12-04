package Practice;

import java.sql.DriverManager;

public class create {

	public static void main(String[] args) {
		
		try
		{
			//class.forName ("com.mysql.jdbc.Driver");
			
			String url="jdbc:mysql://localhost:3306/";
			String username="root";
			String password="pratuu";
			
		java.sql.Connection con=DriverManager.getConnection(url,username,password);
			java.sql.Statement s1=con.createStatement();
			
			String query="create database studenttable";
			
			s1.execute(query);
			
			System.out.println("create database successfully");
			con.close();
			
		}
		
		catch (Exception e)
	
		{
			e.printStackTrace();
		}
			
		

	}

}
