package edu.westga.cs3152.collectiblesmanager.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

import edu.westga.cs3152.collectiblesmanager.Main;

// TODO Clean up the model
public class LoginManager extends BaseManger {
	
	private static String username;
	
	private static Collection<Collectible> collection;
	
	public static String getUsername() {
		return username;
	}
	
	// TODO Document
	public static boolean authorize(String inputedUsername, String inputedPassword) throws SQLException {
		
		String sql = "SELECT * FROM Users";
		
		try (Connection connection = connect();
				Statement stmt = connection.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
			
			while (rs.next()) {
                username = rs.getString("username");
                
                if (inputedUsername.equals(username) && inputedPassword.equals(rs.getString("userPassword"))) {
                	
                	collection = new ArrayList<Collectible>();
                	
                	return true;
                }
                
            }
		}
		
		return false; 
	}
	
	// TODO Document and make verb
	public static Collection<Collectible> userCollection() throws SQLException {

		String sql = "SELECT * FROM Collectible";
		
		try (Connection connection = connect();
				Statement stmt = connection.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
			
			while (rs.next()) {
                
				if (username.equals(rs.getString("username"))) {
					
					Collectible collectible = new Collectible(rs.getString("collName"), rs.getString("collCondition"), rs.getInt("collYear"));
					collection.add(collectible);
				}
                
            }
		}
		
		return collection;
	}

	// TODO Document
	public static void addCollectible(Collectible newCollectible) throws SQLException {
		
		if (collection.size() != 0) {
			collection.clear();
		}
		
		String sql = "INSERT INTO Collectible(username, collName, collCondition, collYear) VALUES (?,?,?,?)";
		
		try (Connection connection = connect();
				PreparedStatement stmt = connection.prepareStatement(sql);) {
			
			stmt.setString(1, username);
			stmt.setString(2, newCollectible.getName());
			stmt.setString(3, newCollectible.getCondition());
			stmt.setInt(4, newCollectible.getYear());
			stmt.executeUpdate();
		}
	}
	
	// TODO Document
	public static Collection<String> getAllowedConditions() {
		
		Collection<String> conditions = new ArrayList<String>();
		
		conditions.add("Bad");
		conditions.add("Good");
		conditions.add("Mint");
		
		return conditions;
	}
}
