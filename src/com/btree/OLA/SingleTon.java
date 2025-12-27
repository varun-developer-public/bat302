package com.btree.OLA;

public class SingleTon {
	private static SingleTon s;

	private SingleTon() {
	}

	public static SingleTon getSingleTon() {
		if(s == null) {
			s = new SingleTon();			
		}

		return s;
	}
}
