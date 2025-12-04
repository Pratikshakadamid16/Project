package Polymorphism;

public class Dconstructoroverloading 
{
	Dconstructoroverloading()
	{
		System.out.println("Hello constructor overloadimg");
	}

	public void show()
	{
		System.out.println("Hello default overloading");
	}
	public static void main(String[] args)
	{
		Dconstructoroverloading obj=new Dconstructoroverloading();
			obj.show();
		

	}

}
