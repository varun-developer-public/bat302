package com.btree.oops;

public class Car {
	String name;
	int no;
	Tyre tyre;
	Engine e;

	public Car() {

	}

	public Car(String name, int no, Tyre tyre, Engine e) {

		this.name = name;
		this.no = no;
		this.tyre = tyre;
		this.e = e;
	}

	public String getName() {
		return name;
	}

	public int getNo() {
		return no;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setNo(int no) {
		this.no = no;
	}

}

class Tyre {
	private int rim;
	private String typeOfTyre;
	private double price;

	public int getRim() {
		return rim;
	}

	public String getTypeOfTyre() {
		return typeOfTyre;
	}

	public double getPrice() {
		return price;
	}

	public void setRim(int rim) {
		this.rim = rim;
	}

	public void setTypeOfTyre(String typeOfTyre) {
		this.typeOfTyre = typeOfTyre;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}

class Engine {
	int horsePower;
	int cc;
	double price;

	public int getHorsePower() {
		return horsePower;
	}

	public int getCc() {
		return cc;
	}

	public double getPrice() {
		return price;
	}

	public void setHorsePower(int horsePower) {
		this.horsePower = horsePower;
	}

	public void setCc(int cc) {
		this.cc = cc;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}