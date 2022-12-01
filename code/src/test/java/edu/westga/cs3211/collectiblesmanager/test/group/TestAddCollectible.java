package edu.westga.cs3211.collectiblesmanager.test.group;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.Group;

class TestAddCollectible {

	private Group testGroup;

	@BeforeEach
	public void setupEach() {
		this.testGroup = new Group("Test");
	}

	@Test
	void testAddNoCollectible() {
		assertEquals(0, this.testGroup.getCollectibles().size());
	}

	@Test
	void testAddOneCollectible() {
		Collectible testCollectible = new Collectible("TestItem", Condition.BAD, 2022);
		this.testGroup.addCollectible(testCollectible);

		assertEquals(1, this.testGroup.getCollectibles().size());
		assertTrue(this.testGroup.getCollectibles().contains(testCollectible));
	}

	@Test
	void testAddTwoCollectible() {
		Collectible testCollectible1 = new Collectible("TestItem1", Condition.BAD, 2022);
		Collectible testCollectible2 = new Collectible("TestItem2", Condition.BAD, 2022);

		this.testGroup.addCollectible(testCollectible1);
		this.testGroup.addCollectible(testCollectible2);

		assertEquals(2, this.testGroup.getCollectibles().size());
		assertTrue(this.testGroup.getCollectibles().contains(testCollectible1));
		assertTrue(this.testGroup.getCollectibles().contains(testCollectible2));
	}

}
