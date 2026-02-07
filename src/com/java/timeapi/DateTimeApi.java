package com.java.timeapi;

import java.time.LocalDate;
import java.time.LocalTime;

public class DateTimeApi {
public static void main(String []args) {
	
	LocalDate datepast=LocalDate.of(2024, 12, 8);
	
	LocalDate dt1=LocalDate.now();
	
	
	System.out.println(dt1.getDayOfMonth());
	
	System.out.println(datepast);
	
System.out.println(LocalTime.now());

	
/*    
 * Old packages = util and sql 
 * these package methods are deprecated 
 * the classes used in package objcfeation are :- 
 * Date dateTime=new Date();      in both packages predifined classes if we want to use them we have to use new keyword
 * 
 */
	
/*
 * joda.org --->> time //-->> joda api / new time api / new date and time api 
 * 
 *                  3 -->> LocalTime
 *                         LocalDate
 *                         LocalDateTime 	
 */
	
}
}
