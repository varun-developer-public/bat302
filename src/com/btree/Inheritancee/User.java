package com.btree.Inheritancee;

public class User {
	private String username;
	private int userid;
	private String role;
	
	public User() {
	}

	public User(String username, int userid, String role) {
		this.username = username;
		this.userid = userid;
		this.role = role;
	}

	public String getUsername() {
		return username;
	}

	public int getUserid() {
		return userid;
	}

	public String getRole() {
		return role;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
	public int profile(int a) {
		System.out.println("User Profile:");
		System.out.println("name: "+ username);
		System.out.println("userId: "+ userid);
		System.out.println("role: "+ role);
		return a;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}
	
}
