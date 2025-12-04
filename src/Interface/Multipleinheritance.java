package Interface;

interface A
{
	void show();
}

interface B
{
	void display();
}

public class Multipleinheritance implements A,B
{

	public void show()
	{
		System.out.println("This is intrface A,B");
	}
	
	public void display()
	{
		System.out.println("This is display method ");
	}
	public static void main(String[] args) {
		Multipleinheritance m=new Multipleinheritance();
		m.show();
		m.display();

	}

}
