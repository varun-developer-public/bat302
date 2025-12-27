package com.btree.Stringg;

public class Parsinggg {
	public static void main(String[] args) throws InterruptedException {
		String str = "selct * from db;";

		int a = Integer.parseInt(str);

		System.out.println(a);
			
				
//		compile time exception
		
		TestString t = new TestString();
		
		try {
			TestString t1 =(TestString) t.clone();
		} catch (CloneNotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Thread.sleep(3000);
		
		short b = Short.parseShort(str);

		System.out.println(b);

		double d = Double.parseDouble(str);

		System.out.println(d);
	}
}
