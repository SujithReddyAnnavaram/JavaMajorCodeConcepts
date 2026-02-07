package com.java.MultiThread;

class Delivery implements Runnable{
	
	synchronized public void  run() {
			
			String name=Thread.currentThread().getName();	
			System.out.println(name);
			
			if(name.equals("Fedex van")) {
			
				Fedex();
			}else if(name.equals("Amazon van")){
				Amazon();	
			}else {
				Bluedart();
			}
			
			
		}
		
		 public void  Fedex(){
			
			System.out.println("This is Fedex Thread is Executing");
			try {
			Thread.sleep(5000);
			}catch(Exception e) {
				System.out.println("Some problem");
			}
			
			System.out.println("Fedex Execution stopped");
			
		}
		public void Amazon(){
			System.out.println("This is Amazon Thread is Executing");
			try {
			Thread.sleep(5000);
			}catch(Exception e) {
				System.out.println("Some problem");
			}
			
			System.out.println("Amazon Execution stopped");
			
		}
		public void Bluedart(){
			System.out.println("This is Bluedart Thread is Executing");
			try {
			Thread.sleep(5000);
			}catch(Exception e) {
				System.out.println("Some problem");
			}
			
			System.out.println("Bluedart Execution stopped");
			
		}

}

public class MultiThreadPrac2 {

	public static void main(String[] args) {
		
		Delivery van=new Delivery();
		
		Thread t1=new Thread(van);
		Thread t2=new Thread(van);
		Thread t3=new Thread(van);
		
		t1.setName("Fedex van");
		t2.setName("Amazon van");
		t3.setName("Bluedart van");
		
		t2.setPriority(4);
		t2.isDaemon();
		
		t1.start();
		t2.start();
		t3.start();

	}

}
