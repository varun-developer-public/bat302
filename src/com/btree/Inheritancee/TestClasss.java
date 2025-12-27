package com.btree.Inheritancee;

public class TestClasss {
	public static void main(String[] args) throws CloneNotSupportedException {
		Parent p = new Parent();
		
		System.out.println(p);
//		System.out.println(p.j);
//		
//		Child c = new Child();
//		System.out.println();
//		c.childMethod();
		
//		User user = new User("Varun",1001,null);
		User user = new Admin("Varun",001,"System");
		System.out.println(user);
		User user1 = (User) user.clone();
		user.profile(5);
		System.out.println(p.equals(user));
	}
}
