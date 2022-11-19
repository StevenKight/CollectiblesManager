package edu.westga.cs3211.collectiblesmanager.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

/**
 * Login manager that handles the login system and giving feedback to view.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class LoginManager extends BaseManager {

	private static String username;

	private static Collection<Collectible> collection;

	/**
	 * Gets the user-name of the user.
	 * 
	 * @return The users user-name.
	 */
	public static String getUsername() {
		return username;
	}

	/**
	 * Check whether the user-name and password given are correct.
	 * 
	 * @param inputedUsername The user-name to verify.
	 * @param inputedPassword The password given to check.
	 * @return true if the user-name and password are valid or false otherwise.
	 * @throws SQLException
	 */
	public static boolean authorize(String inputedUsername, String inputedPassword) throws SQLException {

		if (inputedUsername == null || inputedPassword == null) {
			return false;
		}

		String sql = "SELECT * FROM Users";

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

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

	/**
	 * Creates a username and password if the username does not already exist
	 * 
	 * @precondition username does not already exist in the database
	 * @postcondition username and password are inserted in the database
	 * @return boolean true if added, false if not
	 */
	public static boolean createAccount(String inputedUsername, String inputedPassword) throws SQLException {
		if (inputedUsername == null || inputedPassword == null) {
			return false;
		}
		if (containsUsername(inputedUsername)) {
			return false;
		}

		String sql = Utilities.SQLStrings.INSERT_USER_STATEMENT;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setString(1, inputedUsername);
			stmt.setString(2, inputedPassword);
			stmt.executeUpdate();
		}

		return true;
	}

	/**
	 * Checks the database for a given user. If the statement returns rows, there is
	 * a user that exists with this username
	 * 
	 * @precondition username != null
	 * @postcondition none
	 * @return boolean true if exists, false if not
	 */
	private static boolean containsUsername(String username) throws SQLException {
		String sql = Utilities.SQLStrings.SELECT_SPECIFIC_USER_STATEMENT;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {
			stmt.setString(1, username);
			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Gets the collection for the user that has logged in.
	 * 
	 * @return The collection for the logged in user.
	 * @throws SQLException
	 */
	public static Collection<Collectible> getUserCollection() throws SQLException {

		if (collection.size() != 0) {
			collection.clear();
		}

		String sql = "SELECT * FROM Collectible";

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

			while (rs.next()) {

				if (username.equals(rs.getString("username"))) {

					Collectible collectible = new Collectible(rs.getString("collName"), rs.getString("collCondition"),
							rs.getInt("collYear"));
					collection.add(collectible);
				}

			}
		}

		return collection;
	}

	/**
	 * Adds a new given collectible to the users collection.
	 * 
	 * @param newCollectible The collectible to add to the users collection.
	 * @throws SQLException
	 */
	public static void addCollectible(Collectible newCollectible) throws SQLException {

		if (collection.size() != 0) {
			collection.clear();
		}

		String sql = "INSERT INTO Collectible(username, collName, collCondition, collYear) VALUES (?,?,?,?)";

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setString(1, username);
			stmt.setString(2, newCollectible.getName());
			stmt.setString(3, newCollectible.getCondition());
			stmt.setInt(4, newCollectible.getYear());
			stmt.executeUpdate();
		}
	}

	/**
	 * Gets the allowed values for the condition of a collectible.
	 * 
	 * @return A collection of possible condition values.
	 */
	public static Collection<String> getAllowedConditions() {

		Collection<String> conditions = new ArrayList<String>();

		conditions.add("Bad");
		conditions.add("Good");
		conditions.add("Mint");

		return conditions;
	}

	/**
	 * Logs the user out and removes all data.
	 */
	public static void loggout() {
		username = "";
		collection = new ArrayList<Collectible>();
	}
}
