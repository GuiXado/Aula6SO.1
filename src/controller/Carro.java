package controller;

import java.util.concurrent.Semaphore;

public class Carro extends Thread {
	
	private String[] sentidos = { "NORTE", "SUL", "LESTE", "OESTE" };
	private static Semaphore mutex = new Semaphore(1);
	private int tid, sorte;
	
	public Carro() {
		super();
	}
	
	public void run() {
		tid = (int) threadId();
		sorte = (int)(Math.random() * 4);
		try {
			mutex.acquire();
			cruzamento();
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
		mutex.release();
		}
	}
		

	private void cruzamento() {
		System.out.println(tid+" avançou "+sentidos[sorte]);
		
	}
}
