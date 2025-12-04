package Abstraction;
abstract class parent
{
	parent()
	{
		System.out.println("This is constructor");
	}

int a=100;
abstract public void msg();
public void show()
{
	System.out.println("value of a:" +a);
}
}
public class Childclass  extends parent{
public void msg()
{
	System.out.println("This is abstract method");
	
}
public void show1() {
	System.out.println("This is child class");
	
	}

	public static void main(String[] args) {
		Childclass obj =new Childclass();
		obj.show1();
		obj.show();
		obj.msg();

	}

}
