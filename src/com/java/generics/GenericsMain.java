package com.java.generics;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Sujith{
		   String country() default "India";
		   int age() default 23;
	   }

@Sujith(country="America", age=45)
class Human{
	
}
class Student extends Human{
	
}
class Employee{
	
}


public class GenericsMain {

	public static void main(String[] args) {
		// @ wildcard
		
		Human hm=new Human();
		Student st=new Student();
		Employee emp=new Employee();
		
		ArrayList<?> ls=new ArrayList<>();
		  
		//@ UpperBound
		   ArrayList<? extends Human> ls1=new ArrayList<>();
		  
		   
		   
		   
		  
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   

	}

}
