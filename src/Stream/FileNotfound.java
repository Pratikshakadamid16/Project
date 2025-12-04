package Stream;
import java.io.File;
public class FileNotfound {

	public static void main(String[] args) {
		File f=new File("C:\\Users\\VAISHNAVI\\OneDrive\\Documents\\Pratiksha final seminar report[1].docx");
				
         System.out.println("File is found");
         
         System.out.println(f.getPath());
         System.out.println(f.getName());
         System.out.println(f.lastModified());
         System.out.println(f.isFile());
         System.out.println(f.canRead());
         System.out.println(f.canWrite());
         System.out.println(f.length());
         System.out.println(f);
	}

}



