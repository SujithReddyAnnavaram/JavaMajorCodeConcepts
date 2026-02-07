package com.java.jdbc;
import java.sql.*;

public class prac {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
     
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
		String url="jdbc:mysql://localhost:3306/jdbclearning";
		String user="root";
		String password="jdbcjdbc";
		
    Connection connect=DriverManager.getConnection(url,user,password);
    
    PreparedStatement st=connect.prepareStatement("UPDATE Student SET sname=? WHERE id=?");
    
    st.setString(1,"Sujith Annavaram");
     st.setInt(2,305);
     st.addBatch();
     
     st.setString(1,"Kadarla Charan");
     st.setInt(2,24);
     st.addBatch();

     st.executeBatch();
     
    
     st.close();
     connect.close();


	}

}

