package com.btree.messaging;

public class Message {
	private String text;
	private boolean hasMessage = false;
	
	public synchronized void send(String msg) {
		while(hasMessage) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		text = msg;
		hasMessage = true;
		System.out.println("Sender sent: "+ msg);
		notify(); // receiver notify
	}
	
	public synchronized void receive() {
		while(!hasMessage) {
			
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		System.out.println("Receiver received: "+ text);	
		hasMessage = false;
		notify(); //notify sender
	}
}
