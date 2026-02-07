package com.java.collectionpractice1;
import java.util.*;

public class Collections {

	public static void main(String[] args) {
		ArrayList cs=new ArrayList();
	     cs.add("Annavaram");
	     cs.add("csujith");
	     cs.add("Reddy");
	     cs.add(24);
	     cs.add("Giripay");
	     cs.add(24);
	     cs.add(null);
	     cs.add('A'); 
	     
	      HashSet hs=new HashSet();
	     hs.add("Annavaram");
	     hs.add("sujith");
	     hs.add("Reddy");
	    
	     cs.add(hs);
	     
	     ListIterator i=cs.listIterator(cs.size());
	     
	     System.out.println(cs);
	     
//	     while(i.hasPrevious()) {
//	    	 System.out.println(i.previous());
//	     }

	}

}
