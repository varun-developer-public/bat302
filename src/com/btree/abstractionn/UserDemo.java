package com.btree.abstractionn;

public interface UserDemo {
//	pure abstraction
	public void demo();

	public static final int a = 10;
	
	
	public static void demodemo() {
		System.out.println();
	}
	
	default void demode() {
		System.out.println("Demo method");
	}
}
