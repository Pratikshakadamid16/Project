	package com.Exception;

import java.util.Scanner;

public class AcceptOTP {

	public static void main(String[] args) throws iilegalOTP {
		String otp="123";
		System.out.println("Enter your OTP");
		Scanner sc=new Scanner(System.in);
		String Totp=sc.next();
		
		if(Totp.equals(otp)) {
			System.out.println("Access Allow");
		}
		else {
			throw new iilegalOTP("OTP is not matched please try again");
			
		}
		System.out.println("Rest the code...!");

	}

}
