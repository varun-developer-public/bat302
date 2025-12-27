package com.btree.Stringg;

public class Wrappper {
	public static void main(String[] args) {
		int a = 10;
		System.out.println(a);
		
//		Boxing
		Integer in = Integer.valueOf(a);
		
		System.out.println(in+=5);
		
//		unBoxing
		a = in.intValue();
		
		System.out.println(a);
	}
}
