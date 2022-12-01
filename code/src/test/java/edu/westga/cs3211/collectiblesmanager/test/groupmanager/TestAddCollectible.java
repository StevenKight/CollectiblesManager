package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.BaseManager;
import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestAddCollectible {
	
	private static Collection<String> collectibleNames;
	private int collectiblesBefore;
	
	@BeforeAll
	public static void initialSetup() throws SQLException{
		LoginManager.authorize("Jonathan", "Corley");
		GroupManager.getUserGroups();
	}
	
	@BeforeEach
	public void setupEach() throws SQLException{
		Collection<Collectible> test = GroupManager.getUserCollection();
		this.collectiblesBefore = test.size();
		collectibleNames = new ArrayList<String>();
	}
	
	@AfterEach
	public void undoEach() throws SQLException{
	
		for (String collectible : collectibleNames) {
			String sql = "DELETE FROM Collectible WHERE collName = '" + collectible + "'";
			
			try (Connection connection = BaseManager.connectDatabase();
					PreparedStatement stmt = connection.prepareStatement(sql);) {
				
				stmt.executeUpdate();
			}
			
			sql = "UPDATE SQLITE_SEQUENCE SET SEQ=0 WHERE NAME='Collectible';";
			
			try (Connection connection = BaseManager.connectDatabase();
					PreparedStatement stmt = connection.prepareStatement(sql);) {
				
				stmt.executeUpdate();
			}
		}
	}

	@Test
	void testAddOneCollectible() throws SQLException {
		
		collectibleNames.add("Test One");
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) GroupManager.getUserCollection();
		
		Collectible newCollectible = new Collectible("Test One", Condition.GOOD, 2002);
		GroupManager.addCollectible(newCollectible);
		
		actual = (ArrayList<Collectible>) GroupManager.getUserCollection();
		
		assertEquals(collectiblesBefore +1, actual.size());
		
		assertTrue(actual.contains(newCollectible));
	}
	
	@Test
	void testAddMultipleCollectibles() throws SQLException {
		
		collectibleNames.add("Test One");
		collectibleNames.add("Test Two");
		collectibleNames.add("Test Three");
		
		Collectible newCollectibleOne = new Collectible("Test One", Condition.MINT, 2021);
		Collectible newCollectibleTwo = new Collectible("Test Two", Condition.BAD, 1999);
		Collectible newCollectibleThree = new Collectible("Test Three", Condition.GOOD, 2010);
		GroupManager.addCollectible(newCollectibleOne);
		GroupManager.addCollectible(newCollectibleTwo);
		GroupManager.addCollectible(newCollectibleThree);
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) GroupManager.getUserCollection();
		
		assertEquals(collectiblesBefore + 3, actual.size());
		
		assertTrue(actual.contains(newCollectibleOne));
		assertTrue(actual.contains(newCollectibleTwo));
		assertTrue(actual.contains(newCollectibleThree));
	}

}
