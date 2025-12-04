package database;

import java.sql.DriverManager;

public class create {

	public static void main(String[] args) {
		try
		{
			//class.forName ("com.mysql.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/sports";
			String userName="root";
			String password="pratuu";
			java.sql.Connection con=DriverManager.getConnection(url,userName,password);
			
			java.sql.Statement s1=con.createStatement();
			
			String query="create table t1(srno int,Name varchar(30),city varchar(30))";
			s1.execute(query);
			System.out.println(" create table successfully");
			con.close();
			
			
		}
		
			catch(Exception e)
		{
				e.printStackTrace();
		}

	}



	}


