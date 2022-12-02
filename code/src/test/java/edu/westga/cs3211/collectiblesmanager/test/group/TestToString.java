package edu.westga.cs3211.collectiblesmanager.test.group;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Group;

class TestToString {

	@Test
	void testString() {
		Group testGroup = new Group("Test Group");
		
		assertEquals("Test Group", testGroup.toString());
	}

}
