package com.nk.week2.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.nk.week2.model.RegisterForm;

public class RegisterDao {
	
	private static final String INSERT_USERS_SQL = " INSERT INTO registerHash" + 
			" (username, password, email, mob) VALUES " + 
						"( ?, ?, ?, ?);";
	
	private static final String CHECK_USER_SQL =
		    "SELECT username FROM registerHash WHERE username = ?";
	

	
	private boolean userExists(String username) throws ClassNotFoundException {

	    Class.forName("com.mysql.cj.jdbc.Driver");

	    try (Connection connection = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/comp",
	            "root",
	            "Qwerty12345");

	         PreparedStatement ps = connection.prepareStatement(CHECK_USER_SQL)) {

	        ps.setString(1, username);
	        ResultSet rs = ps.executeQuery();
	        return rs.next();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	
	public RegisterForm selectUser(String username) throws ClassNotFoundException  {
		
		RegisterForm user = null;

	    Class.forName("com.mysql.cj.jdbc.Driver");

	    try (Connection connection = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/comp",
	            "root",
	            "Qwerty12345");

	         PreparedStatement ps = connection.prepareStatement(
	            "SELECT * FROM registerHash WHERE username = ?")) {

	        ps.setString(1, username);

	        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            user = new RegisterForm();
		            user.setUsername(rs.getString("username"));
		            user.setPassword(rs.getString("password"));
		            user.setEmail(rs.getString("email"));
		            user.setMob(rs.getString("mob"));
		        }
		    } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		return user;
		
	}
	
	public int registerUser(RegisterForm r) throws ClassNotFoundException {
		
		 if (userExists(r.getUsername())) {
		        return 0;
		    }

		 
		int result = 0;
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/comp", "root", "Qwerty12345");
			PreparedStatement ps = connection.prepareStatement(INSERT_USERS_SQL)){
			ps.setString(1, r.getUsername());
			ps.setString(2, r.getPassword());
			ps.setString(3, r.getEmail());   
			ps.setString(4, r.getMob());
			
			result = ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
}
