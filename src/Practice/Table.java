package Practice;

import java.sql.DriverManager;


public class Table {

	public static void main(String[] args) {
		
		try
		{
			//class.forName ("com.mysql.jdbc.Driver");
			
			String url="jdbc:mysql://localhost:3306/studentTable";
			String username="root";
			String password="pratuu";
			
			java.sql.Connection con=DriverManager.getConnection(url,username,password);
			java.sql.Statement s1=con.createStatement();
			
			String query="create table Student( Roll_NO int,Student_name varchar(20),Age int,Branch_id int)";
			
			s1.execute(query);
			
			System.out.println("create table successfully");
			con.close();
			
		}
		
		catch (Exception e)
	
		{
			e.printStackTrace();
		}
			
		


		}

	}


