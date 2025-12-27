package com.btree.atm;

public class ATMMain {
	public static void main(String[] args) {
		
		BankAccount sharedBankAccount = new BankAccount();
		
		ATMUsers dhana = new ATMUsers(sharedBankAccount, "DhanaShree", 10000);
		ATMUsers aish = new ATMUsers(sharedBankAccount, "Aish", 10000);
		
		dhana.start();
		aish.start();
	}
}
