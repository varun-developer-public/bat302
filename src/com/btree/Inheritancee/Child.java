package com.btree.Inheritancee;

class Child extends Parent {
	 private int i = 50;
	 int j = 60;
	
	protected void childMethod() {
		System.out.println("Child "+this.j);
		System.out.println("Parent "+super.j);
		System.out.println("This is from Child Method..");
	}
}

class S{
	public static void main(String[] args) {
		Parent p = new Parent();
		Parent ch = new Child();
		Child cd = (Child)ch;
	}
}