package edu.westga.cs3211.collectiblesmanager.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Manager for the groups
 * 
 * @author Gavin Coppola
 * @version Fall 2022
 *
 */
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

		if (groups == null || groups.size() != 0) {
			groups = new ArrayList<Group>();
			collection = new Group("Main");
			groups.add(collection);
		}

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_ALL_GROUPS);

			while (rs.next()) {

				if (LoginManager.getUsername().equals(rs.getString("username"))
						&& !checkGroupExistance(rs.getString("groupName"))) {
					groups.add(new Group(rs.getString("groupName")));
				}

			}
		}

		loadUserInformation();
		return groups;
	}

	/**
	 * Adds a group to the database
	 * 
	 * @param groupName the group to add
	 * @return true if added, false if not
	 * @throws SQLException
	 */
	public static boolean addUserGroup(String groupName) throws SQLException {

		if (!checkGroupExistance(groupName)) {

			String sql = Utilities.SQLStrings.INSERT_GROUP;
			try (Connection connection = connectDatabase();
					PreparedStatement insertStmt = connection.prepareStatement(sql);) {

				insertStmt.setString(1, LoginManager.getUsername());
				insertStmt.setString(2, groupName);
				insertStmt.executeUpdate();
			}
			
			getUserGroups();
			return true;
		}

		return false;
	}

	/**
	 * Removes a user group from the database
	 * 
	 * @param groupName the group to remove
	 * @return boolean true if removed, false if not
	 * @throws SQLException
	 */
	public static boolean removeUserGroup(String groupName) throws SQLException {

		if (checkGroupExistance(groupName)) {

			String sql = Utilities.SQLStrings.DELETE_GROUP;
			try (Connection connection = connectDatabase();
					PreparedStatement insertStmt = connection.prepareStatement(sql);) {

				insertStmt.setString(1, LoginManager.getUsername());
				insertStmt.setString(2, groupName);
				insertStmt.executeUpdate();
			}
			
			getUserGroups();
			return true;
		}

		return false;
	}

	/**
	 * Gets the UserCollection
	 * 
	 * @return Collection the collection of collectibles
	 * @throws SQLException
	 */
	public static Collection<Collectible> getUserCollection() throws SQLException {
		return collection.getCollectibles();
	}

	/**
	 * Adds a new given collectible to the users collection.
	 * 
	 * @param newCollectible The collectible to add to the users collection.
	 * @throws SQLException
	 */
	public static void addCollectible(Collectible newCollectible) throws SQLException {

		resetSequencing();

		String sql = Utilities.SQLStrings.INSERT_COLLECTIBLE;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setString(1, LoginManager.getUsername());
			stmt.setString(2, newCollectible.getName());
			stmt.setString(3, newCollectible.getCondition().getValue());
			stmt.setInt(4, newCollectible.getYear());
			stmt.executeUpdate();
		}

		String groupBefore = collection.getName();
		getUserGroups();

		for (Group group : groups) {
			if (group.getName().equals(groupBefore)) {
				changeCollection(group.getName());
				break;
			}
		}
	}

	/**
	 * Adds a new given collectible to the specified group.
	 * 
	 * @param newCollectible The collectible to add to the users collection.
	 * @param groupName      the name of the group to add the collectible in
	 * @throws SQLException
	 * @return boolean true if added, false if not
	 */
	public static boolean addCollectibleToGroup(Collectible newCollectible, String groupName) throws SQLException {

		resetSequencing();

		if (containsCollectible(newCollectible, groupName)) {

			if (collection.getCollectibles().contains(null)) {
				collection.removeCollectible(null);
			}

			return false;
		}

		if (!containsCollectible(newCollectible, "Main")) {
			addCollectible(newCollectible);
		}

		String sql = Utilities.SQLStrings.INSERT_SPECIFIC_GROUP_COLLECTIBLES;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {
			stmt.setString(1, LoginManager.getUsername());
			stmt.setString(2, groupName);
			stmt.setString(3, String.valueOf(newCollectible.getID()));
			stmt.executeUpdate();
		}

		sql = Utilities.SQLStrings.DELETE_EMPTY_GROUP;
		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setString(1, LoginManager.getUsername());
			stmt.setString(2, groupName);
			stmt.executeUpdate();
		}

		getUserGroups();

		for (Group group : groups) {
			if (group.getName().equals(groupName)) {
				changeCollection(group.getName());
				break;
			}
		}

		if (collection.getCollectibles().contains(null)) {
			collection.removeCollectible(null);
		}

		return true;
	}

	/**
	 * Removes the Collectible from the group
	 * 
	 * @param collectible the collectible in the collection
	 * @throws SQLException
	 */
	public static void removeCollectible(Collectible collectible) throws SQLException {

		String sql = Utilities.SQLStrings.DELETE_COLLECTIBLE;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setInt(1, collectible.getID());
			stmt.executeUpdate();
		}

		sql = Utilities.SQLStrings.UPDATE_COLLECTIBLE_GROUP;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setString(1, LoginManager.getUsername());
			stmt.setString(2, collection.getName());
			stmt.setInt(3, collectible.getID());
			stmt.executeUpdate();
		}

		resetSequencing();
	}

	/**
	 * Removes a collectible from a given group
	 * 
	 * @param collectible the collectible to remove
	 * @param groupName   the group to remove it from
	 * @throws SQLException
	 * @return boolean true if added false if not
	 */
	public static boolean removeCollectibleFromGroup(Collectible collectible, String groupName) throws SQLException {

		if (!containsCollectible(collectible, groupName)) {
			return false;
		}
		String sql = Utilities.SQLStrings.DELETE_COLLECTIBLE_FROM_GROUP;

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {
			stmt.setInt(1, collectible.getID());
			stmt.setString(2, groupName);
			stmt.setString(3, LoginManager.getUsername());
			stmt.executeUpdate();
		}

		getUserGroups();
		if (!checkGroupExistance(groupName)) {
			addUserGroup(groupName);
			getUserGroups();

			for (Group group : groups) {
				if (group.getName().equals(groupName)) {
					changeCollection(group.getName());
					break;
				}
			}
		}

		return true;
	}

	/**
	 * Gets the collection for the user that has logged in.
	 * 
	 * @param id The id of the collectible to retrieve.
	 * 
	 * @return The collection for the logged in user.
	 * @throws SQLException
	 */
	public static Collectible getCollectible(int id) throws SQLException {

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_ALL_COLLECTIBLES);

			while (rs.next()) {

				if (id == rs.getInt("ID")) {

					Collectible collectible = new Collectible(rs.getString("collName"),
							Condition.of(rs.getString("collCondition")), rs.getInt("collYear"));
					collectible.setID(rs.getInt("ID"));

					return collectible;
				}

			}
		}

		return null;
	}

	/**
	 * Changes the collection
	 * 
	 * @param groupSelected selected group
	 */
	public static void changeCollection(String groupSelected) {

		for (Group group : groups) {
			if (group.getName().equals(groupSelected)) {
				collection = group;
				break;
			}
		}
	}

	/**
	 * Gets the allowed values for the condition of a collectible.
	 * 
	 * @return A collection of possible condition values.
	 */
	public static Collection<String> getAllowedConditions() {

		Collection<String> conditions = new ArrayList<String>();

		conditions.add(Condition.BAD.getValue());
		conditions.add(Condition.GOOD.getValue());
		conditions.add(Condition.MINT.getValue());

		return conditions;
	}

	/**
	 * Checks if a group contains a collectible in the database
	 * 
	 * @param collectible the collectible to check
	 * @param groupName   the group to check
	 * @return boolean true if it contains, false if not
	 * @throws SQLException
	 */
	public static boolean containsCollectible(Collectible collectible, String groupName) throws SQLException {
		String sql = Utilities.SQLStrings.SELECT_SPECIFIC_COLLECTIBLE_FROM_SPECIFIC_GROUP;

		try (Connection connection = BaseManager.connectDatabase();
				PreparedStatement stmt = connection.prepareStatement(sql);) {
			stmt.setString(1, groupName);
			stmt.setString(2, LoginManager.getUsername());
			stmt.setInt(3, collectible.getID());

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				return true;
			}
		}
		return false;
	}

	private static void loadUserInformation() throws SQLException {
		collection.getCollectibles().clear();
	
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

	/**
	 * Checks if a group exists with the given group name
	 * 
	 * @param groupName the group to check
	 * @return boolean true if it exists, false if not
	 * @throws SQLException
	 */
	private static boolean checkGroupExistance(String groupName) throws SQLException {
		for (Group group : groups) {
			if (group.getName().equals(groupName)) {
				return true;
			}
		}
		return false;
	}

	private static boolean checkGroup(Group group, ResultSet rs) throws SQLException {
		return group.getName().equals(rs.getString("groupName"))
				&& LoginManager.getUsername().equals(rs.getString("userName"));
	}

	private static void resetSequencing() throws SQLException {
		String sql = Utilities.SQLStrings.RESET_SEQUENCE_COLLECTIBLE;

		try (Connection connection = BaseManager.connectDatabase();
				PreparedStatement stmt = connection.prepareStatement(sql);) {

			stmt.setInt(1, getMaxId());
			stmt.executeUpdate();
		}
	}

	private static int getMaxId() throws SQLException {
		Collection<Integer> ids = new ArrayList<Integer>();
		try (Connection connection = BaseManager.connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_COLLECTIBLE_ID);

			while (rs.next()) {
				ids.add(rs.getInt("ID"));
			}
		}

		int max = Integer.MIN_VALUE;
		for (int value : ids) {
			if (value > max) {
				max = value;
			}
		}

		return max;
	}

}
