package com.btree.oops;

import java.util.Scanner;

public class TestClass {
	public static void main(String[] args) {
		
		Tyre ty = new Tyre();
		Engine e = new Engine();
		Car c = new Car("Hyundai",6352,ty,e);
		Car c1 = new Car("Honda",6352,ty,e);
		Car c2 = new Car("TVS",6352,ty,e);
		
		Car [] cars = {c,c1,c2};
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter age");
		int age = sc.nextInt();
		
		sc.nextLine();
		
		
		System.out.println("Enter Name:");
		String namee = sc.nextLine();
		
		sc.nextInt();
		System.out.println(age);
		System.err.println(namee);
		
//		for (int i = 0; i < cars.length ; i++) {
//			System.out.println(cars[i].name);
//		}
	
 
		
		sc.close();
		
		
	}
}
