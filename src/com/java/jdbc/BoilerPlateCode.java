package com.java.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class BoilerPlateCode {

	static{
			try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			}
			catch(Exception e) 
			{
			System.out.println("Exception Register handled");
		    }
			
          }
	
	public static Connection getConnection() throws Exception
	{
		String url="jdbc:mysql://localhost:3306/jdbclearning";
		String user="root";
		String password="jdbcjdbc";
		return DriverManager.getConnection(url,user,password);
		
	}
	
	public static Statement createStatement() {
		return BoilerPlateCode.createStatement();
	}

}
