package com.btree.learning;

public class Resutaurant {
	public static void main(String[] args) {
		Order order1= new Order(5,"Varun",55.00);
		System.out.println(order1);
		System.out.println(order1.getTableNumber());
		System.out.println(order1.getName());
		System.out.println(order1.getPrice()+ 100);
		order1.setName("Aishwarya");
		System.out.println(order1.getName());

		Order order2 = new Order();
		Order order3 = new Order(13,"kumar");
		System.out.println(order2);
	}
}
