package com.java.jdbc;

import java.sql.*;

public class jdbclearning {
    
	static Connection connect=null;
	static Statement statement=null;
	public static void main(String[] args)  {
		
		 
		try {
		connect =BoilerPlateCode.getConnection();
		
      	statement=connect.createStatement();
      	
        String sql="INSERT INTO Student(id,sname,sage,svill) VALUES(23,'Sujith',28,'GIRIPALLY')";
		int n=statement.executeUpdate(sql);
		
		System.out.println(n);
		
		if(n==0) {
			System.out.println("Nothing is updated inthe table");
		}else {
			System.out.println("Updated in the table please check ");
		}
		
		}catch(Exception e) {
			System.out.println("connection Exception handled");
		}
		
	   finally{
		   try {
		statement.close();
		connect.close();
		   }catch(Exception e) {
			   System.out.println("finally close exception handled");
		   }
		}
	}

}
