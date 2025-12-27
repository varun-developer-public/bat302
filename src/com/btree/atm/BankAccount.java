package com.btree.atm;

public class BankAccount {
	private int balance = 10000;
	
	public void withdraw(String user, int amount) {
		
		System.out.println(user + " is trying to withdraw amount: "+amount);
		
		synchronized (this) {
		if(balance>=amount) {
			System.out.println("processing withdrwal");
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				balance -= amount;
			
			System.out.println(user+" withdraw successfull, Remaning balance: "+balance);
		}else {
			System.err.println(user+ " Insufficient Balance");
		}
		}
		
		System.out.println("-----------------------");
	}
}
