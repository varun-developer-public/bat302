package com.btree.messaging;

public class Receiver extends Thread{
	
	private Message message;
	
	public Receiver(Message message) {
		this.message = message;
	}
	
	@Override
	public void run() {
		message.receive();
		message.receive();
		message.receive();
	}
}
