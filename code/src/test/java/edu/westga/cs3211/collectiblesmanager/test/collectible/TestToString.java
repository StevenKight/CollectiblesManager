package edu.westga.cs3211.collectiblesmanager.test.collectible;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;

class TestToString {

	@Test
	void testString() {
		Collectible collectible = new Collectible("Name", Condition.MINT, 2000);
		
		String expected = "Name" + " in " + Condition.MINT.getValue() + " condition from " + 2000;
		assertEquals(expected, collectible.toString());
	}

}
