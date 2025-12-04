package Exam;
import java.util.*;
public class Overloading {
double area;

	

	public void Area(double b, double h) {
		
		
		
		area=b*h;
		System.out.println("area of reactangle is:" +area);
		
	}
	public void Area(double b, double h,double a) {
		
		area =(a)*(b*h);
		
		
		System.out.println("area of triangle is:" +area);
		
	}
	
	public static void main(String[] args) {
		Overloading sc=new Overloading();
		sc.Area(23, 21);
		sc.Area(34, 21,0.5);

	}

}
