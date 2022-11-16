package edu.westga.cs3211.collectiblesmanager.model;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Base class for the manager classes to derive from.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class BaseManager {
	
	private static final String DATABASE_DB = "collectiblesDatabase.db";
	
	/**
     * Connect to a sample database
     * 
	 * @return Connection to database
     */
    public static Connection connectDatabase() {
    	
		String databaseFile = System.getProperty("user.dir") + "\\resources\\sqlite\\" + DATABASE_DB;
    	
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
