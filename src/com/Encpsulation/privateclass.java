package com.Encpsulation;

public class privateclass {

	private int a=200;
	
	public void show()
	{
		System.out.println("value of a:"+a);
	}
	public static void main(String[] args) {
		privateclass obj=new privateclass();
		System.out.println("In main value of a :"+a);
       obj.show();
	}

}
