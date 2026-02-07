package com.java.jdbc;

import java.sql.*;
import java.util.Scanner;

public class tesstt {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
		String url="jdbc:mysql://localhost:3306/jdbclearning";
		String user="root";
		String password="jdbcjdbc";
		Connection connect = DriverManager.getConnection(url,user,password);
		
		//Statement statement = connect.createStatement();
		
		String bahu="INSERT INTO Student(id,sname,sage,svill) VALUES (?,?,?,?)";	
		PreparedStatement ps=connect.prepareStatement(bahu);
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Please enter the details below in to database");
		System.out.println("Please enter the Student id : ");
		Integer id=sc.nextInt();
		System.out.println("Please enter the Student name : ");
		String sname=sc.next();
		System.out.println("Please enter the Student age : ");
		Integer sage=sc.nextInt();
		System.out.println("Please enter the Student village : ");
		String svill=sc.next();
		
		ps.setInt(1, id);
		ps.setString(2, sname);
		ps.setInt(3, sage);
		ps.setString(4,svill);
		
	     int n=ps.executeUpdate();
	    if(n!=0) {
	    	System.out.println("Database Updated Please check");
	    }else {
	    	System.out.println("Database not Updated Please check");
	    }
	      
	      ps.close();
		//statement.close();
		connect.close();
		
	}

}
