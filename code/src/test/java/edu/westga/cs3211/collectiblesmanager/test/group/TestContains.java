package edu.westga.cs3211.collectiblesmanager.test.group;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.Group;

class TestContains {

	@Test
	void testGroupContainsCollectible() {
		Group newGroup = new Group("group");
		Collectible collectible = new Collectible("Collectible", Condition.GOOD, 2000);
		newGroup.addCollectible(collectible);
		assertEquals(true, newGroup.contains(collectible));
	}

	@Test
	void testGroupNotContainCollectible() {
		Group newGroup = new Group("group");
		Collectible collectibleOne = new Collectible("Collectible", Condition.GOOD, 2000);
		Collectible collectibleTwo = new Collectible("Collectible", Condition.BAD, 2000);
		newGroup.addCollectible(collectibleOne);
		assertEquals(false, newGroup.contains(collectibleTwo));
	}
	
	@Test
	void testGroupEmpty() {
		Group newGroup = new Group("group");
		Collectible collectible = new Collectible("Collectible", Condition.GOOD, 2000);
		assertEquals(false, newGroup.contains(collectible));
	}
}
