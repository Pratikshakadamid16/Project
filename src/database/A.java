package database;

import java.sql.DriverManager;

public class A {

	public static void main(String[] args) {
		try
		{
			//class.forName ("com.mysql.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/";
			String userName="root";
			String password="pratuu";
			java.sql.Connection con=DriverManager.getConnection(url,userName,password);
			
			java.sql.Statement s1=con.createStatement();
			
			String query="create database sports";
			s1.execute(query);
			System.out.println("database create successfully");
			con.close();
			
			
		}
		
			catch(Exception e)
		{
				e.printStackTrace();
		}

	}
}
