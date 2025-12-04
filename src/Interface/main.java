package Interface;
import java.util.*;

interface client
{
	public void input();
	public void output();
}
class developer implements client
{
	String name;
	double salary;
	
	
	public void input()
	{
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter your name");
		name=obj.next();
		System.out.println("Enter your salary");
		salary=obj.nextDouble();
	}
		
public void output()
{
	System.out.println("Employee name is:"+name);
	System.out.println("salary is:"+salary);
}
public class Main 
{


	public static void main(String args[]) {
	developer d=new developer();
		d.input();
		d.output();
		
			}

	}

}
