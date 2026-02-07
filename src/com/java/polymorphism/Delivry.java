package com.java.polymorphism;

public class Delivry {
	
	private FastGo fz;
	
	public void setAmz(FastGo fz) {
		this.fz=fz;
	}
	
	public void wakeup() {
		fz.delivery();
	}
}
