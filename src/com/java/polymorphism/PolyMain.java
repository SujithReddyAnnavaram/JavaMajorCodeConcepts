package com.java.polymorphism;

public class PolyMain {

	public static void main(String[] args) {
		
		Delivry dl=new Delivry();
		
		dl.setAmz(new FedEx());
		dl.wakeup();
		dl.setAmz(new Amazon());
		dl.wakeup();
		
		
		
		
		
	
	}

}
