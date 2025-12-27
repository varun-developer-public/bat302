package com.btree.learning;

public class Order {

	private int tableNumber;
	private String name;
	private double price;
	
	public void setName(String name) {
		this.name = name;
	}
	public int getTableNumber() {
		return tableNumber;
	}
	public String getName() {
		return name;
	}
	public double getPrice() {
		return price;
	}
//	default constructor
	public Order() {}
	
	public Order(int tableNumber) {
		this.tableNumber = tableNumber;
	}
	
	public Order(int tableNumber, String name) {
		this(tableNumber); //this statement
		this.name = name;
	}
	public Order(int tableNumber, String name, double price) {
		this(tableNumber,name);
		this.price = price;
	}
}
