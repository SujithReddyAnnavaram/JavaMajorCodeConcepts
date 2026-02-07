package com.java.MultiThread;

class Justeat extends Thread{
	
		public void run() {
			
			System.out.println("Justeat is executing");
			
			Thread thread=Thread.currentThread();
			String t=thread.getName();
			
			System.out.println(t+" is executing");
			
			try {
			Thread.sleep(5000);;
			}catch(Exception e) {
				System.out.println("Some Problem");
			}
			System.out.println(t+" is exceuted");
			
		}
	
}
class Ubereats extends Thread{
		public void run() {
			System.out.println("Uber is executing");
			Thread thread=Thread.currentThread();
			String t=thread.getName();
			System.out.println(t+" is executing");
			try {
			Thread.sleep(5000);;
			}catch(Exception e) {
				System.out.println("Some Problem");
			
			}
			System.out.println(t+" is exceuted");
}
}
class Deliveroo extends Thread{
		public void run() {
			System.out.println("Deliveroo is executing");
			Thread thread=Thread.currentThread();
			String t=thread.getName();
			
			System.out.println(t+" is executing");
			try {
			Thread.sleep(5000);;
			}catch(Exception e) {
				System.out.println("Some Problem");
			
			}
			System.out.println(t+" is exceuted");
}
}

public class MultiThreadPrac1 {

	public static void main(String[] args) {
		
		Justeat js=new Justeat();
		Ubereats us=new Ubereats();
		Deliveroo ds=new Deliveroo();
		
		js.setName("JustEat Thread");
		us.setName("UberEats Thread");
		ds.setName("Deliveroo Thread");
		
		System.out.println(js.isAlive());
		System.out.println(us.isAlive());
		System.out.println(ds.isAlive());
		
		js.start();
		us.start();
		ds.start();
		
		System.out.println(js.isAlive());
		System.out.println(us.isAlive());
		System.out.println(ds.isAlive());

	}

}
