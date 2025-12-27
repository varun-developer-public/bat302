package com.btree.OLA;

public class Cab {
	
	public void book() {
		System.out.println("Cab Booked!");
	}
	public void price() {
		System.out.println(0);
	}

}

class Auto extends Cab{
	public void price() {
		System.out.println(400);
	}
}


class Bike extends Cab{
	public void price() {
		System.out.println(170);
	}
}

class SedonCar extends Cab{
	public void price() {
		System.out.println(600);
	}
}