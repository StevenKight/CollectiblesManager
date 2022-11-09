package edu.westga.cs3152.collectiblesmanager.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

import edu.westga.cs3152.collectiblesmanager.Main;

public class LoginManager {
	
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
	
	// TODO Document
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
	
	/**
     * Connect to a sample database
     * 
	 * @return Connection to database
     */
    public static Connection connect() {
    	
		String databaseFile = System.getProperty("user.dir") + "\\sqlite\\" + Main.getDatabaseDb();
    	
    	Connection connection = null;
    	
    	try {
			connection = DriverManager.getConnection("jdbc:sqlite:/" + databaseFile);
        } catch (Exception e)  {
			System.err.println(e.getClass().getName() + ": " + e.getMessage());
			System.exit(0);
        }
        
        return connection;
    }
}
