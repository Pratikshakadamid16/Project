package com.String;

public class Stringbufferanbuilder {

	public static void main(String[] args) {
		StringBuffer r=new StringBuffer("Hello Java");
		
		System.out.println(r.capacity());
		System.out.println(r.insert(2, "Y"));
		System.out.println(r.append(20));
		System.out.println(r.append("PP"));
		System.out.println(r.delete(1, 3));
		
		StringBuilder sr= new StringBuilder("Programming");
		System.out.println(r.capacity());
		}

}
