package Abstraction;

 class abs

{
	 void demo()
	{
		System.out.println("Moon");
	}
}
public class Abstract1 extends abs
{
	void show()
	{
		System.out.println("Sun");
	}



	public static void main(String[] args) {
		Abstract1 obj=new Abstract1();
		obj.demo();
		obj.show();

	}

}
