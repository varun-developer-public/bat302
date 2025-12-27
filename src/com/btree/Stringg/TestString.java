package com.btree.Stringg;

import com.btree.exceptionss.AgeException;

public class TestString {
	public static void main(String[] args) {
		
	
		
	
		
//		try & catch 
		
		try {
			
			int a = 5;
			int arr[]= {1,2,2};
			System.out.println(arr[1]);
			System.out.println("jjjjj");

			
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Index is Wrong..");
		}catch(ArithmeticException a) {
			System.err.println("Invalid input Zero");
		}catch(Throwable e) {
			System.out.println("Unknown error..");
		}
		finally {
			System.out.println("thank youuu");
		}
		
//		throws
		

		
		
		
		
		
		
		
		
		
		
		
		
//		int age = 15;
//		
//		if(age>=18) {
//			System.out.println("He can able to vote!");
//		}else {
//			throw new AgeException();
//		}
//		
//		
//		System.out.println("thank youuu");
//		
//		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		StringBuilder name = new StringBuilder("Varun");
//		
//		name.reverse();
//
//		
//		String str = String.valueOf(name);
//		
//		
//		int a = Integer.valueOf(10);
//		
//		
//		System.out.println(str);
//		
		
//		char [] ch = name.toCharArray();
//		int [] a = {1,2,3,4,5};
//		String res ="";
//		
//		for (int i = ch.length-1; i >=0; i--) {
//			res+=ch[i];
//		}
//		for (int i = a.length-1; i >= 0; i--) {
//			System.out.print(a[i]);
//		}
//		
//		System.out.println(res);
//		
//		String pass = "vAr@n123";
//		
////		slug generator
//		String slug = "Data Analytics Course in Chennai";
//		System.err.println("data-analytics-course-in-chennai");
//		
//		slug = slug.toLowerCase();
//		System.out.println(slug);
//		slug = slug.replace(" ", "-");
//		System.out.println(slug);
//		
//		
		
		
//		String str = new String("Varun Kumar");
//		
//		System.out.println(str.length());
//		System.out.println(str.charAt(10));
//		System.out.println(str.indexOf('p'));
//		System.out.println(str.toUpperCase());
//		System.out.println(str.toLowerCase());
//		System.out.println(str.contains("runner"));
//		System.out.println(str.replace("run","o"));
//		System.out.println(str.substring(5,11));
//		System.out.println(str.startsWith("Var"));
//		System.out.println(str.endsWith("r"));
//		char [] ch = str.toCharArray();
//		System.out.println(Arrays.toString(ch));
//		String [] strarr = str.split("m");
//		for (int i = 0; i < strarr.length; i++) {
//			System.out.println(strarr[i].toUpperCase());
//		}
//		System.out.println(Arrays.toString(strarr));
	}
	
	public static void demo() throws InterruptedException,ArithmeticException {
		Thread.sleep(500);
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
}
