package edu.westga.cs3211.collectiblesmanager.model;

/**
 * Utilities Class to create and modify strings for the application
 * 
 * @author Gavin Coppola
 * @version Fall 2022
 */
public class Utilities {

	/**
	 * All App fxml constants
	 * 
	 * @author Gavin Coppola
	 * @version Fall 2022
	 */
	public static final class AppConstants {

		public static final String MAIN_GUI_FXML = "../view/MainPage.fxml";
		public static final String ADD_GUI_FXML = "../view/AddPage.fxml";
		public static final String CREATE_ACCOUNT_FXML = "../view/CreateAccountPage.fxml";
		public static final String LOGIN_FXML = "../view/Login.fxml";
		public static final String MANAGE_GROUPS_FXML = "../view/ManageGroups.fxml";
		public static final String PASSWORD_REQUIREMENTS_REGEX = "((?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,12})";
	}

	/**
	 * All SQL statements
	 * 
	 * @author Gavin Coppola
	 * @version Fall 2022
	 */
	public static final class SQLStrings {

		public static final String DATABASE_DB = "collectiblesDatabase.db";
		public static final String RESET_SEQUENCE_COLLECTIBLE = "UPDATE SQLITE_SEQUENCE SET SEQ=? WHERE NAME='Collectible';";
		public static final String SELECT_ALL_USERS = "SELECT * FROM Users";
		public static final String SELECT_ALL_COLLECTIBLES = "SELECT * FROM Collectible";
		public static final String SELECT_COLLECTIBLE_ID = "SELECT ID FROM Collectible";
		public static final String SELECT_ALL_GROUPS = "SELECT * FROM UserGroups";
		public static final String SELECT_SPECIFIC_USER = "SELECT Username FROM Users WHERE Username = ?";
		public static final String SELECT_SPECIFIC_GROUP_COLLECTIBLES = "SELECT ID FROM UserGroups WHERE groupName = ? AND Username = ?";
		public static final String SELECT_SPECIFIC_COLLECTIBLE_FROM_SPECIFIC_GROUP = "SELECT ID FROM UserGroups WHERE groupName = ? AND Username = ? AND ID = ?";
		public static final String INSERT_USER = "INSERT INTO Users(username, userPassword) VALUES (?,?)";
		public static final String INSERT_GROUP = "INSERT INTO UserGroups(username, groupName) VALUES (?,?)";
		public static final String INSERT_SPECIFIC_GROUP_COLLECTIBLES = "INSERT INTO UserGroups(username, groupName, ID) VALUES (?,?,?)";
		public static final String INSERT_COLLECTIBLE = "INSERT INTO Collectible(username, collName, collCondition, collYear) VALUES (?,?,?,?)";
		public static final String DELETE_COLLECTIBLE = "DELETE FROM Collectible WHERE ID = ?";
		public static final String DELETE_COLLECTIBLE_FROM_GROUP = "DELETE FROM UserGroups WHERE ID = ? AND groupName = ? AND username = ?";
		public static final String DELETE_GROUP = "DELETE FROM UserGroups WHERE username = ? AND groupName = ?;";
		public static final String DELETE_EMPTY_GROUP = "DELETE FROM UserGroups WHERE username = ? AND groupName = ? AND ID is null;";
		public static final String UPDATE_COLLECTIBLE_GROUP = "UPDATE UserGroups SET ID = null WHERE username = ? AND groupName = ? AND ID = ?";
	}

	/**
	 * All Error Messages
	 * 
	 * @author Gavin Coppola
	 * @version Fall 2022
	 */
	public static final class ExceptionMessages {

		public static final String NULL_NAME = "Name cannot be null.";
		public static final String BLANK_NAME = "Name cannot be blank.";
		public static final String NULL_CONDITION = "Condition cannot be null.";
		public static final String LOWER_BOUND_YEAR = "Year cannot be 0 or less.";
		public static final String PASSWORD_MATCH_ERROR = "Passwords do not match!";
		public static final String PASSWORD_REQUIREMENTS_ERROR = "Password does not meet requirements.";
		public static final String USERNAME_ERROR_HEADER = "Username Error";
		public static final String USERNAME_ERROR_TITLE = "Username already exists.";
		public static final String USERNAME_ERROR_MESSAGE = "Please choose a new username.";

	}
}
