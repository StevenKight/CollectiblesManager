package edu.westga.cs3211.collectiblesmanager.test.group;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.Group;

class TestRemoveCollectible {

	private static Group testGroup;
	private static Collectible testCollectible1;
	private static Collectible testCollectible2;

	@BeforeAll
	static void setupEach() {
		testGroup = new Group("Test");
		
		testCollectible1 = new Collectible("TestItem1", Condition.BAD, 2022);
		testCollectible2 = new Collectible("TestItem2", Condition.BAD, 2022);
		
		testGroup.addCollectible(testCollectible1);
		testGroup.addCollectible(testCollectible2);
	}
	
	@Test
	void testRemoveNonexistant() {
		testGroup.removeCollectible(new Collectible("TestItem3", Condition.BAD, 2022));
		assertEquals(2, testGroup.getCollectibles().size());
	}
	
	@Test
	void testRemoveOne() {
		testGroup.removeCollectible(testCollectible1);
		assertEquals(1, testGroup.getCollectibles().size());
	}
	
	@Test
	void testRemoveTwo() {
		testGroup.removeCollectible(testCollectible2);
		assertEquals(0, testGroup.getCollectibles().size());
	}
}
