package com.btree.Inheritancee;

public class Admin extends User{
	private String roleType;

	public Admin(String username, int userid,String roleType) {
		super(username,userid,"ADMIN");
		this.roleType = roleType;
	}
	
	public int profile(int a) {
		super.profile(5);
		System.out.println("Admin type: "+ roleType);
		return a;
	}
	
}
