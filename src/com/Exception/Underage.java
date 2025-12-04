package com.Exception;


class voting extends Exception
{
	voting(String msg)
	{
		super(msg);
	}
	
public class Underage {

	public static void main(String[] args) 
	{
		int age=16;
		try
		{
			if(age<18)
			{
				System.out.println("you allow for voting");
			}
			else
			{
				throw new voting("you cannot vote as your age below");
			}
			
		}
		catch(voting e)
		{
			e.printStackTrace();
		}
	}
		

}
}


