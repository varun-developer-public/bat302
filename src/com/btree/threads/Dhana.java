package com.btree.threads;

public class Dhana extends Thread {
	@Override
	public void run() {
		
		for (int i = 0; i <= 5; i++) {
			System.err.println("Downloading.."+i*20+"%");
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		System.out.println("downloaded successfultt..");
	}
}
