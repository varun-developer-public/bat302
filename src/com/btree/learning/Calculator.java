package com.btree.learning;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		boolean flag = true;
		System.out.println("Enter Number 1: ");
		int num1 = sc.nextInt();
//		double num1 = 10.5;
		System.out.println("Enter Number 2: ");
//		double num2 = 20.3;
		int num2 = sc.nextInt();

		while(flag) {
			System.out.println("Welcome to Calc");
			System.out.println("1. Add");
			System.out.println("2. Sub");
			System.out.println("3. Mul");
			System.out.println("4. Div");
			System.out.println("5. Exit");
			System.out.print("please enter a choice>>>: ");
			
			int key = sc.nextInt();
			switch(key) {
			case 1 : add(num1,num2); break;
			case 2 :  break;
			case 3 : System.err.println("Thank you..."); flag = false; break;
				default: System.err.println("Invalid Input");
			}
		}
	}
	
	public static void add(int a, int b) {
		System.out.println("Addition of "+a+" and "+b+" is "+ (a+b));
	}
	public static void add(double a, double b) {
		System.err.println("Addition of "+a+" and "+b+" is "+ (a+b));		
	}
	public static void add(int a, double b) {
		System.err.println("Addition of "+a+" and "+b+" is "+ (a+b));		
	}
	public static void add(char a, String b) {
		System.err.println("Addition of "+a+" and "+b+" is "+ (a+b));		
	}
	public static void add(short a, short b) {
		System.err.println("Addition of "+a+" and "+b+" is "+ (a+b));		
	}
}
