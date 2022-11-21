package edu.westga.cs3211.collectiblesmanager.test.group;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.westga.cs3211.collectiblesmanager.model.Group;

class TestConstructor {

	@ParameterizedTest
	@CsvSource (value = {"null, 'name is null'", "'', name is empty", "' ', name is blank"}, 
				nullValues={"null"})
	void testInalidConstructor(String name, String testName) {
		assertThrows(IllegalArgumentException.class, () -> {
			new Group(name);
		});
	}
	
	@Test
	void testValidConstructor() {
		Group testGroup = new Group("Test");
		
		assertEquals("Test", testGroup.getName());
		assertEquals(0, testGroup.getCollectibles().size());
	}

}
