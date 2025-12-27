package com.btree.learning;

import java.util.Scanner;

public class Patternss {
	public static void main(String[] args) {

		Scanner sc =  new Scanner(System.in);
		boolean flag = true;
		
		while(flag) {
			System.out.println("Welcome to BTree App");
			System.out.println("1. Solid Square Pattern");
			System.out.println("2. Hollow Square Pattern");
			System.out.println("3. Exit");
			System.out.print("please enter a choice(1/2/3): ");
			
			int key = sc.nextInt();
			switch(key) {
			case 1 : squareSolidPattern(sc); break;
			case 2 : squareHollowPattern(sc); break;
			case 3 : System.err.println("Thank you..."); flag = false; break;
				default: System.err.println("Invalid Input");
			}
		}
		
	}
	public static int rowInput(Scanner sc) {
		System.out.println("-----------Enter No of Rows---------: ");
		int row = sc.nextInt();
		return row;
		
	}
	public static int colInput(Scanner sc) {
		System.out.println("-----------Enter No of Cols---------: ");
		int col = sc.nextInt();
		return col;
	}
	
	
	public static void squareSolidPattern(Scanner sc) {
		int row = rowInput(sc);
		int col = colInput(sc);
		
		for(int i =0; i<row;i++) {
			for(int j = 0; j<col; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void squareHollowPattern(Scanner sc) {

		int row = rowInput(sc);
		int col = colInput(sc);

		for(int i =0; i<row;i++) {
			for(int j = 0; j<col; j++) {
				if(i==0 || i==row-1 || j==0 || j== col-1) {	
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
	}
}
