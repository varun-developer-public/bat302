package com.btree.atm;

public class ATMUsers extends Thread {
	
	private BankAccount account;
	private String user;
	private int amount;
	
	public ATMUsers(BankAccount account, String user, int amount) {
		this.account = account;
		this.user = user;
		this.amount = amount;
	}

	@Override
	public void run() {
		account.withdraw(user, amount);
	}
	
}
