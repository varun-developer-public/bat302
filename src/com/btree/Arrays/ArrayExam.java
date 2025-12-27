package com.btree.Arrays;

import java.util.Arrays;

public class ArrayExam {
	public static void main(String[] args) {
		int num = 5;
		int [] number = {1,2,5,9,0};
		String [] numberss = new String[5];
		numberss[1] = "Varun";
		numberss[4] = "Dhanashree";
		System.out.println(num);
		
		for (int i = 0; i < 5 ; i++) {
			System.out.println(numberss[i]);
		}
		;
		System.out.println(Arrays.toString(numberss));
	}
}
