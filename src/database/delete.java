package database;

import java.sql.DriverManager;

public class delete {

	public static void main(String[] args) {
		
		try
		{
			//class.forName ("com.mysql.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/sports";
			String userName="root";
			String password="pratuu";
			java.sql.Connection con=DriverManager.getConnection(url,userName,password);
			
			java.sql.Statement s1=con.createStatement();
			
			String query="delete into t1 values(1,'Pratiksha','Pakistan'";
			s1.execute(query);
			System.out.println("  successfully delete");
			con.close();
			
			
		}
		
			catch(Exception e)
		{
				e.printStackTrace();
		}

	}



	

	}


