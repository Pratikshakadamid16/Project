package database;

import java.sql.DriverManager;

public class connection {

	public static void main(String[] args) {
		
		try
		{
			//class.forName ("com.mysql.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/";
			String userName="root";
			String password="pratuu";
			java.sql.Connection con=DriverManager.getConnection(url,userName,password);
			
			System.out.println("Successfully connected");

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
