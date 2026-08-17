package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class MYSQLConnectivity {
 public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/bloodsync";
		String username = "root";
		String password = "yash";
	    try {
	    	Connection conn = DriverManager.getConnection(url,username,password);
	    	Statement st = conn.createStatement();
	    	String query ="SELECT * FROM students";
	    	ResultSet rs = st.executeQuery(query);
	    	
	    	while(rs.next()) {
	    		String name = rs.getString("name");
	    		String email = rs.getString("email");
	    		System.out.println(name+"\t"+email);
	    	}
	    	conn.close(); //not a big deal
	    }catch(SQLException ex) {
	    	ex.printStackTrace();
	    }
 }
}
