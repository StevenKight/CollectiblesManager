package edu.westga.cs3211.collectiblesmanager.test.collectible;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;

class TestEquals {

	@Test
	void testEqualsCollectiblesAreEqual() {
		Collectible collectibleOne = new Collectible("Name", Condition.MINT, 2000);
		Collectible collectibleTwo = new Collectible("Name", Condition.MINT, 2000);
		assertEquals(true, collectibleOne.equals(collectibleTwo));
	}

	@Test
	void testEqualsCollectiblesAreNotEqual() {
		Collectible collectibleOne = new Collectible("Name", Condition.BAD, 2000);
		Collectible collectibleTwo = new Collectible("Name", Condition.GOOD, 2000);
		assertEquals(false, collectibleOne.equals(collectibleTwo));
	}

}
