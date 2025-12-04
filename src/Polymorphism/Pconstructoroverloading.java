package Polymorphism;

public class Pconstructoroverloading {

	Pconstructoroverloading()
	{
		System.out.println("Hello  constructor overloading");
	}
	
	Pconstructoroverloading(String msg)
	{
		System.out.println("Hello "+msg);
	}
	
	Pconstructoroverloading(int a)
	{
	System.out.println("Hello"+a);	
	}
	void show ()
	{
		System.out.println("Hello default overloading");
	}
	
	
	
		
	
	public static void main(String[] args) {
    Pconstructoroverloading obj =new Pconstructoroverloading();
    Pconstructoroverloading obj1=new Pconstructoroverloading("Good morning");
    Pconstructoroverloading obj2=new Pconstructoroverloading("1000");
	}

}


