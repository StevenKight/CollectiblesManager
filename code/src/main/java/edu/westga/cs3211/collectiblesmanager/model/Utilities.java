package edu.westga.cs3211.collectiblesmanager.model;

/**
 * Utilities Class to create and modify strings for the application
 * 
 * @author Gavin Coppola
 * @version Fall 2022
 */
public class Utilities {
	/**
	 * All SQL statements
	 * 
	 * @author Gavin Coppola
	 * @version Fall 2022
	 */
	public static final class SQLStrings {
		public static final String INSERT_USER_STATEMENT = "INSERT INTO Users(username, userPassword) VALUES (?,?)";
		public static final String SELECT_SPECIFIC_USER_STATEMENT = "SELECT Username FROM Users WHERE Username = ?";
	}

	/**
	 * All Error Messages
	 * 
	 * @author Gavin Coppola
	 * @version Fall 2022
	 */
	public static final class ErrorMessages {

	}
}
