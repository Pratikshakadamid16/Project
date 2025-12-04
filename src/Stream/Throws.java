package Stream;

import java.io.FileInputStream;
import java.io.IOException;

public class Throws {

	public static void main(String[] args) throws IOException 
	{
		FileInputStream f=new FileInputStream("C:\\Users\\VAISHNAVI\\OneDrive\\Documents\\Pratiksha final seminar report[1].docx");
		f.read();
		System.out.println(f.read());
		System.out.println("Rest of the code......!");
	}
		
}