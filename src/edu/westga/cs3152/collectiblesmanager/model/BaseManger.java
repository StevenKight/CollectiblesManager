package edu.westga.cs3152.collectiblesmanager.model;

import java.sql.Connection;
import java.sql.DriverManager;

import edu.westga.cs3152.collectiblesmanager.Main;

public class BaseManger {
	/**
     * Connect to a sample database
     * TODO Move to another static class?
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
