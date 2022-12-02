package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.BaseManager;
import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.Group;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;
import edu.westga.cs3211.collectiblesmanager.model.Utilities;

class TestAddCollectibleToGroup {

	private static Group group;
	private static ArrayList<Collectible> collectibles;
	
	@BeforeAll
	public static void initialSetup() throws SQLException{
		LoginManager.authorize("Anja", "Remshagen");
		
		groupExists();
		
		ArrayList<Group> groups = (ArrayList<Group>) GroupManager.getUserGroups();
		group = groups.get(1);
		GroupManager.changeCollection(group.getName());
	}
	
	@BeforeEach
	public void setupEach() throws SQLException{
		collectibles = new ArrayList<Collectible>();
	}
	
	@AfterEach
	public void removeAdded() throws SQLException {
		for (Collectible name : collectibles) {
			this.removeCollectibles(name);
			GroupManager.removeCollectibleFromGroup(name, group.getName());
		}
	}
	
	@Test
	void testAddOneCollectible() throws SQLException {
		Collectible newCollectibleOne = new Collectible("Test One", Condition.MINT, 2021);
		newCollectibleOne.setID(getNextId());
		
		collectibles.add(newCollectibleOne);
		GroupManager.addCollectibleToGroup(newCollectibleOne , group.getName());
		
		ArrayList<Collectible> afterAdding = (ArrayList<Collectible>) GroupManager.getUserCollection();
		assertEquals(1, afterAdding.size());
		assertTrue(afterAdding.contains(newCollectibleOne));
	}
	
	@Test
	void testAddTwoCollectible() throws SQLException {
		Collectible newCollectibleOne = new Collectible("Test One", Condition.MINT, 2021);
		newCollectibleOne.setID(getNextId());
		
		collectibles.add(newCollectibleOne);
		GroupManager.addCollectibleToGroup(newCollectibleOne , group.getName());
		
		Collectible newCollectibleTwo = new Collectible("Test Two", Condition.MINT, 1999);
		newCollectibleTwo.setID(getNextId());
		
		collectibles.add(newCollectibleTwo);
		GroupManager.addCollectibleToGroup(newCollectibleTwo , group.getName());
		
		ArrayList<Collectible> afterAdding = (ArrayList<Collectible>) GroupManager.getUserCollection();
		assertEquals(2, afterAdding.size());
		assertTrue(afterAdding.contains(newCollectibleOne));
		assertTrue(afterAdding.contains(newCollectibleTwo));
	}
	
	@Test
	void testAddMultipleCollectible() throws SQLException {
		Collectible newCollectibleOne = new Collectible("Test One", Condition.MINT, 2021);
		newCollectibleOne.setID(getNextId());
		
		collectibles.add(newCollectibleOne);
		GroupManager.addCollectibleToGroup(newCollectibleOne , group.getName());
		
		Collectible newCollectibleTwo = new Collectible("Test Two", Condition.MINT, 1999);
		newCollectibleTwo.setID(getNextId());
		
		collectibles.add(newCollectibleTwo);
		GroupManager.addCollectibleToGroup(newCollectibleTwo , group.getName());
		
		Collectible newCollectibleThree = new Collectible("Test Three", Condition.MINT, 2010);
		newCollectibleThree.setID(getNextId());
		
		collectibles.add(newCollectibleThree);
		GroupManager.addCollectibleToGroup(newCollectibleThree , group.getName());
		
		ArrayList<Collectible> afterAdding = (ArrayList<Collectible>) GroupManager.getUserCollection();
		assertEquals(3, afterAdding.size());
		assertTrue(afterAdding.contains(newCollectibleOne));
		assertTrue(afterAdding.contains(newCollectibleTwo));
		assertTrue(afterAdding.contains(newCollectibleThree));
	}
	
	// TODO Test adding duplicate
	
	private void removeCollectibles(Collectible collectible) throws SQLException {
		String sql = "DELETE FROM Collectible WHERE collName = '" + collectible.getName() + "'";
		
		try (Connection connection = BaseManager.connectDatabase();
				PreparedStatement stmt = connection.prepareStatement(sql);) {
			
			stmt.executeUpdate();
		}
	}
	
	private int getNextId() throws SQLException {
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
		
		return max + 1;
	}
	
	private static void groupExists() throws SQLException {
		boolean exists = false;
		for (Group group : GroupManager.getUserGroups()) {
			if (group.getName().equals("Test Group Main")) {
				exists = true;
			}
		}
		
		if (!exists) {
			GroupManager.addUserGroup("Test Group Main");
		}
	}

}
