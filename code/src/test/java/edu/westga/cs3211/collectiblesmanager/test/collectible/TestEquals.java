package edu.westga.cs3211.collectiblesmanager.test.collectible;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;

class TestEquals {

	@Test
	void testEqualsCollectiblesAreEqual() {
		Collectible collectibleOne = new Collectible("Name","Good", 2000);
		Collectible collectibleTwo = new Collectible("Name","Good", 2000);
		assertEquals(true, collectibleOne.equals(collectibleTwo));
	}
	
	@Test
	void testEqualsCollectiblesAreNotEqual() {
		Collectible collectibleOne = new Collectible("Name","Good", 2000);
		Collectible collectibleTwo = new Collectible("Name","Bad", 2000);
		assertEquals(false, collectibleOne.equals(collectibleTwo));
	}

}
