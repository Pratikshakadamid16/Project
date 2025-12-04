package Exam;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		
		
		
		
		System.out.println("Enter two number");
		Scanner obj=new Scanner(System.in);
	int a=obj.nextInt();
	int b= obj.nextInt();
	System.out.println("Enter your operation");
	int op=obj.nextInt();
		
		switch(op)
		{
		
		case 1:;
			System.out.println( a+b);
			break;
			
		case 2:
			System.out.println(a-b);
			break;
			
		case 3:
			System.out.println(a*b);
             break;
             
		case 4:
				System.out.println(a/b);
				break;
				
			
				
		}
	}





	



	}


