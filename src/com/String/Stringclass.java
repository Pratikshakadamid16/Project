package com.String;

public class Stringclass {

	
	public static void main(String[] args) {
		String s="Hello java";
		String str=new String("Java programming language");
		
		System.out.println(s);
		System.out.println(str);
		
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		System.out.println(s.length());
		System.out.println(s.charAt(1));
		
		System.out.println(s.contains("m")); 
		System.out.println(s.hashCode());
		System.out.println(s.indexOf("I"));
		String s1=" ";
		//s1.isBlank()
		System.out.println(s.isBlank());
		System.out.println(s.isEmpty());
		
		System.out.println(s.lastIndexOf("j"));
		System.out.println(s.repeat(2));
		System.out.println(s.replace("H","J"));
		System.out.println(s);
		
		System.out.println(s.equals("Hello java"));
		System.out.println(s.equalsIgnoreCase("Hello Java"));
		
		System.out.println(s.startsWith("h"));
		System.out.println(s.endsWith("a"));
		
		System.out.println(s.split(s1));
		
		String c= "  Pratiksha ";
		System.out.println(c.trim());
		
		String s5="Java Programming Language";
		String str1[]= s5.split("-");
		
		for(int i=0;i<str1.length;i++)
		{
			System.out.println(str1[i]);
		}
		
		String s6=s.join(s5,"Hey",str);
		System.out.println(s6);
		
		System.out.println(s.concat(s5));
		
		System.out.println(s.substring(2));
		System.out.println(s);
		
		
		
		
	}

}
