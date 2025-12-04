package com.Exception;

public class Nestedfinally {

	public static void main(String[] args) {
		String a="Pratuu";
		System.out.println(a.toUpperCase());
		try {
			String b=null;
			System.out.println(b.toUpperCase());
		}
		catch(NullPointerException e) {
			e.printStackTrace();
		}
		finally
		{
			try {
				System.out.println(10/0);
				
			}
			catch(ArithmeticException e) {
				e.printStackTrace();
			}
			finally {
				System.out.println("connection close");
				
			}
		}
		System.out.println("main method");
	}
	

}
