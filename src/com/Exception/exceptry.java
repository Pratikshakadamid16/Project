package com.Exception;

public class exceptry {

	public static void main(String[] args) {
		
		try {
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println(c);
		}
		catch (Exception e)
		{
			e.printStackTrace();
         System.out.println("We can't zero");
		}
        System.out.println("Rest of the code...");
	}

}
