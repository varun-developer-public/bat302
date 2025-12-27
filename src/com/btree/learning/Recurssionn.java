package com.btree.learning;

public class Recurssionn {
	
	
	int a =50;
	public static void main(String[] args) {
//		System.out.println(demo(5));
//		System.out.println(a);
		System.out.println("vkkkdewk");
	}
	
	public int demo(int a) {
		
		if(a == 0) {
			return 50;
		}
		System.out.println("Hiiiii"+a);
		
		return demo(a-1);
	}
	
	
	static {
		System.out.println("odoedeo");
	}
	{
		
		System.out.println("IIB");
	}
	
}
