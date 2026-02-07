package com.java.MultiThread;


class Display1 implements Runnable {
	
	public void run() {
		view();
	}

	public void view() {
		System.out.println(Thread.currentThread().getName());
		try {
			System.out.println("Helloo There");
				Thread.sleep(5000);
				System.out.println("Sujith NIcee");
						}catch(Exception e) {
							
						}
					}
	
}
class Sub1 implements Runnable{
	
	public void run() {
		substract();
	}
	
	public void substract() {
		System.out.println(Thread.currentThread().getName());
	   	System.out.println(2+5);
	}
}

class Mul1 implements Runnable{
	
	public void run() {
		multiply();
	}
	public void multiply() {
		System.out.println(Thread.currentThread().getName());
		System.out.println(2*5);
	}
}
public class MultiThread2 {

	public static void main(String[] args) {
		
		Display1 d=new Display1();
		Mul1 m=new Mul1();
		Sub1 s=new Sub1();
		
		Thread t1=new Thread(d);
		Thread t2=new Thread(m);
		Thread t3=new Thread(s);
		
		t1.setName("Display Class Thread");
		t2.setName("Mul Class Thread");
		t3.setName("Sub Class Thread");
		
		t1.start();
		t2.start();
		t3.start();
		
		
		
		


	}

}
