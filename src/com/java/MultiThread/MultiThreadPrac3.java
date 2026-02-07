package com.java.MultiThread;

class Library implements Runnable{
	

	String java=new String("Java");
	String dsa=new String("Dsa");
	String aws=new String("aws");
	
	 public void run() {
		String Name=Thread.currentThread().getName();
		
		if(Name.equals("Charan")) {
		try {
			  
			System.out.println("Charan came to library");
			Thread.sleep(5000);
			synchronized(java) {
			System.out.println("Charan took "+java);
			Thread.sleep(5000);
			 synchronized(dsa) {
			System.out.println("Charan took "+dsa);
			Thread.sleep(5000);
			synchronized(aws) {
			System.out.println("Charan took "+aws);
			Thread.sleep(5000);
			}
			 }
			}
		}catch(Exception e) {
			System.out.println("Some Problem");
		}
		}else {
			try {
				
				System.out.println("Abhi came to library");
				Thread.sleep(5000);
				synchronized(aws) {
						System.out.println("Abhi took "+java);
						Thread.sleep(5000);
						 synchronized(dsa) {
						System.out.println("Abhi took "+dsa);
						Thread.sleep(5000);
						synchronized(java) {
						System.out.println("Abhi took "+aws);
						Thread.sleep(5000);
						}
						 }
						}
				
				
			}catch(Exception e) {
				
				System.out.println("Some Problem");
		}
	}
	
}
}

public class MultiThreadPrac3 {

	public static void main(String[] args) {
		
		Library lb=new Library();
		
		Thread t1=new Thread(lb);
		Thread t2=new Thread(lb);
		
		t1.setName("Charan");
		t2.setName("Abhi");
		
		t1.start();
		t2.start();

	}

}
