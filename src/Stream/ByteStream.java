package Stream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;



public class ByteStream {

	public static void main(String[] args) throws IOException{
		

		//FileInputStream f=new FileInputStream("p");
		//f.read();
		int ch;
		//ch=f.read();
	//	System.out.println(ch);
		
		
		//while((ch= f.read())!=-1)
		{
		//	System.out.print((char)ch);
		}
		
		FileOutputStream fout=new FileOutputStream("newabc.txt");
		System.out.println("File is created");
		
		fout.write(65);
		fout.write(80);
		

	}

}
