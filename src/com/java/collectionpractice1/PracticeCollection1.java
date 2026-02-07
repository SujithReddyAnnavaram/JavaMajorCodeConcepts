package com.java.collectionpractice1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public class PracticeCollection1{

	public static void main(String[] args) {
		
     CopyOnWriteArrayList cs=new CopyOnWriteArrayList();
     cs.add("Annavaram");
     cs.add("csujith");
     cs.add("Reddy");
     cs.add(24);
     cs.add("Giripay");
     cs.add(24);
     cs.add(null);
     cs.add('A'); 
     
     Iterator tr=cs.iterator();
      while(tr.hasNext()) {
    	  System.out.println(tr.next());
    	  cs.add("Mythilee");
      }
     
     
	}

}
