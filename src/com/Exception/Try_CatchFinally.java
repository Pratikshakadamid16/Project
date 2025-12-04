package com.Exception;
import java.util.*;
public class Try_CatchFinally 
{
	public static void main(String [] args)
	{
		try
		{
			int a;
			int b;
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the first number");
			a=sc.nextInt();
			System.out.println("Enter the second number");
			b=sc.nextInt();
			
			String s="java";
			System.out.println(s.length());
			System.out.println(s.charAt(5));
			
			System.out.println("Division is" +(a/b));
		}
			
			 
			catch(Exception e)
			{
				e.printStackTrace();
			}
		
		finally
		{
			System.out.println("This is finally blog");
		}
			
		System.out.println("Rest of the code.......");

			
		
			
			 
		
	
		
		
		
		
			
		
		}
	
	
	
	
	
}
		
		
	


