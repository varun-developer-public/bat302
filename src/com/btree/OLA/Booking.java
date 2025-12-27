package com.btree.OLA;

public class Booking {
	public static void main(String[] args) {
		
		SingleTon s1 = SingleTon.getSingleTon();
		SingleTon s2 = SingleTon.getSingleTon();
		SingleTon s3 = SingleTon.getSingleTon();
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		
		Cab c = new SedonCar();
		System.out.println(c);
		if(c instanceof Auto) {
			Auto a = (Auto)c;
			a.price();
			a.book();
		}else if(c instanceof SedonCar){
			SedonCar s = (SedonCar)c;	
			s.price();
			s.book();
		}else if(c instanceof Bike) {
			Bike b = (Bike)c;
			b.price();
			b.book();
		}
	
	}
}
