package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.Group;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestRemoveCollectibleFromGroup {

	private static Group group;
	
	@BeforeAll
	public static void initialSetup() throws SQLException{
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
		
		ArrayList<Group> groups = (ArrayList<Group>) GroupManager.getUserGroups();
		group = groups.get(1);
		GroupManager.changeCollection(group.getName());
	}
	
	@AfterEach
	public void removeAdded() throws SQLException {
		for (Collectible name : group.getCollectibles()) {
			GroupManager.removeCollectibleFromGroup(name, group.getName());
		}
	}
	
	@Test
	void testRemoveFromGroupWithOneItem() {
		Collectible testCollectible = new Collectible("Test item",Condition.GOOD, 2003);
		group.addCollectible(testCollectible);
		group.removeCollectible(testCollectible);
		assertEquals(0, group.getCollectibles().size());
	}
	
	@Test
	void testRemoveFromGroupWithMultipuleItems() {
		Collectible testCollectibleOne = new Collectible("Test item one",Condition.GOOD, 2003);
		Collectible testCollectibleTwo = new Collectible("Test item two",Condition.GOOD, 1997);
		Collectible testCollectibleThree = new Collectible("Test item three",Condition.GOOD, 2022);
		group.addCollectible(testCollectibleOne);
		group.addCollectible(testCollectibleTwo);
		group.addCollectible(testCollectibleThree);
		group.removeCollectible(testCollectibleOne);
		assertEquals(2, group.getCollectibles().size());
	}

	
}
