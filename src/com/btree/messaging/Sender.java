package com.btree.messaging;

public class Sender extends Thread{
	private Message message;
	
	public Sender(Message message) {
		this.message = message;
	}

	@Override
	public void run() {
		message.send("Hello!!");
		message.send("How are You?");
		message.send("BYE!!");
	}
	
	
}
