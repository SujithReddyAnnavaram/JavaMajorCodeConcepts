package com.java.generics;

import java.util.*;

class Test{
	String Name;
    int Age;
    double salary;
    
    Test(String name,int age,double sal){
   	 
   	 this.Name=name;
   	 this.Age=age;
   	 this.salary=sal;
   	 
   	 System.out.println("Constructor Result : "+Name+" "+Age+" "+salary);
   	 
    }
}
public class GenericsPrac1 {
	@Override
	public String toString() {
		return "GenericsPrac1 []";
	}

	public static void main(String[] args) {
		
        ArrayList<Test> ar=new ArrayList<>();
        
        ar.add(new Test("Sujith",27,35000.00));
        ar.add(new Test("Rupesh",36,67000.00));
        
        System.out.println(ar);
        
        
	}
    
	

}
