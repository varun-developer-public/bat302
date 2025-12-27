package com.btree.oops;

public class ATM {
	public static void main(String[] args) {
		
		UserAccount [] usersArray = new UserAccount[100];
		
		UserAccount varun = new UserAccount("Varun Saravanan", "ACC001", 5000.0, "1234");
		UserAccount aishwarya = new UserAccount("Aishwarya", "ACC002", 5000.0, "1234");
		UserAccount dhanashree = new UserAccount("Dhanashree", "ACC003", 5000.0, "1234");
		usersArray[0]= varun;
		usersArray[1]= aishwarya;
		usersArray[2]= dhanashree;
		
		System.out.println("List of Accounts");
		for (int i = 0; i < usersArray.length; i++) {
			if(usersArray[i]!= null) {
				System.out.println(usersArray[i].getName());
				System.out.println(usersArray[i].getAccountNumber());
				System.out.println("---------------------");				
			}
		}
		
	}
}
