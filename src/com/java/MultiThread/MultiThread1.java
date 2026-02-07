package com.java.MultiThread;
class Display extends Thread{
	
	public void run() {
		view();
	}
	public void view() {
		try {
			System.out.println("Helloo There");
				Thread.sleep(5000);
				System.out.println("Sujith NIcee");
						}catch(Exception e) {
							
						}
					}
	
}
class Sub extends Thread{
	public void run() {
		substract();
	}
	public void substract() {
	   	System.out.println(2+5);
	}
}

class Mul extends Thread{
	public void run() {
		multiply();
	}
	public void multiply() {
		System.out.println(2*5);
	}
}

public class MultiThread1 {
public static void main(String []args) {
	
	Display s=new Display();
	Sub s1=new Sub();
	Mul m=new Mul();
	
	s.start();
	s1.start();
	m.start();
	
}
}
