package com.btree.messaging;

public class WhatsApp {
	public static void main(String[] args) {
		Message message = new Message();
		
		Sender sender = new Sender(message);
		Receiver receiver = new Receiver(message);
		
		sender.start();
		receiver.start();
	}
}
