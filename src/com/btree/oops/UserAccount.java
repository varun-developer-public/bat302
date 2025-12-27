package com.btree.oops;

public class UserAccount {
	private String name;
	private String accountNumber;
	private double balance;
	private String pin;
	
	public UserAccount(String name, String accountNumber, double balance, String pin) {
		this.name = name;
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.pin = pin;
	}

	public String getName() {
		return name;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public double getBalance(String enteredPin) {
		if(this.pin.equals(enteredPin)) {
			return balance;			
		}else {
			System.err.println("Invalid Pin");
			return 0;
		}
	}
	
	public void withdraw(double amount, String enteredPin) {
		if(!this.pin.equals(enteredPin)){
			System.out.println("Invalid Pin");
			return;
		}
		
		if(amount<=0) {
			System.err.println("Invalid amount");
		}else if(amount > balance) {
			System.out.println("Insufficient Balance");
		}else {
			balance -= amount;
			System.out.println("Withdrawal of "+ amount + " is success");
			System.out.println("Remaining Balance "+ balance);
		}
	}
	
	public void changePin(String oldPin, String newPin) {
		if(oldPin.equals(this.pin)) {
			this.pin = newPin;
			System.out.println("pin Changed");
		}else {
			System.err.println("incorrect pin. failed");
		}
	}
}
