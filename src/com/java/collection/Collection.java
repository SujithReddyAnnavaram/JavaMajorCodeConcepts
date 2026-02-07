package com.java.collection;

import java.util.*;

public class Collection {

	public static void main(String[] args) {
		HashSet hs=new HashSet();
		
		hs.add(5);
		hs.add(20);
		hs.add(100);
		hs.add(null);
		
		System.out.println(hs);
		
		Iterator itr=hs.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		((HashSet) itr).add(4);
		}
		
		

	}

}
