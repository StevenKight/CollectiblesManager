package edu.westga.cs3211.collectiblesmanager.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GroupManager extends BaseManager {

	private static Group collection;

	private static List<Group> groups;

	/**
	 * Gets the groups for the user that has logged in.
	 * 
	 * @return The groups for the logged in user.
	 * @throws SQLException
	 */
	public static Collection<Group> getUserGroups() throws SQLException {

		if (groups == null) {
			groups = new ArrayList<Group>();
		} else if (groups.size() != 0) {
			groups.clear();
		}

		collection = new Group("Main");
		groups.add(collection);

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_ALL_GROUPS);

			while (rs.next()) {

				if (LoginManager.getUsername().equals(rs.getString("username"))) {
					groups.add(new Group(rs.getString("groupName")));
				}

			}
		}

		loadUserInformation();
		return groups;
	}

	public static Collection<Collectible> getUserCollection() {
		return collection.getCollectibles();
	}

	/**
	 * Adds a new given collectible to the users collection.
	 * 
	 * @param newCollectible The collectible to add to the users collection.
	 * @throws SQLException
	 */
	public static void addCollectible(Collectible newCollectible) throws SQLException {

		String sql = Utilities.SQLStrings.INSERT_COLLECTIBLE;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setString(1, LoginManager.getUsername());
			stmt.setString(2, newCollectible.getName());
			stmt.setString(3, newCollectible.getCondition());
			stmt.setInt(4, newCollectible.getYear());
			stmt.executeUpdate();
		}

		collection.addCollectible(newCollectible);
	}

	/**
	 * Gets the collection for the user that has logged in.
	 * 
	 * @return The collection for the logged in user.
	 * @throws SQLException
	 */
	public static Collectible getCollectible(int ID) throws SQLException {

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_ALL_COLLECTIBLES);

			while (rs.next()) {

				if (ID == rs.getInt("ID")) {

					Collectible collectible = new Collectible(rs.getString("collName"), rs.getString("collCondition"),
							rs.getInt("collYear"));
					return collectible;
				}

			}
		}

		return null;
	}

	private static void loadUserInformation() throws SQLException {

		loadCollectibles();

		loadGroups();

	}

	private static void loadGroups() throws SQLException {
		for (Group group : groups) {
			try (Connection connection = connectDatabase()) {

				Statement stmt = connection.createStatement();
				ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_ALL_GROUPS);

				while (rs.next()) {

					if (checkGroup(group, rs)) {
						group.addCollectible(getCollectible(rs.getInt("ID")));
					}
				}
			}
		}
	}

	private static void loadCollectibles() throws SQLException {
		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_ALL_COLLECTIBLES);

			while (rs.next()) {

				if (LoginManager.getUsername().equals(rs.getString("userName"))) {

					collection.addCollectible(getCollectible(rs.getInt("ID")));
				}

			}
		}
	}

	public static void changeCollection(String groupName) {

		for (Group group : groups) {
			if (group.getName().equals(groupName)) {
				collection = group;
			}
		}
	}

	private static boolean checkGroup(Group group, ResultSet rs) throws SQLException {
		return group.getName().equals(rs.getString("groupName"))
				&& LoginManager.getUsername().equals(rs.getString("userName"));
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

}
