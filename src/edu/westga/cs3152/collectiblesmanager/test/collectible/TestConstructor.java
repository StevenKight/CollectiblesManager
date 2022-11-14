package edu.westga.cs3152.collectiblesmanager.test.collectible;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.westga.cs3152.collectiblesmanager.model.Collectible;

class TestConstructor {

	@ParameterizedTest
	@CsvSource (value = {"null, 'name is null'", "'', name is empty", "' ', name is blank"}, 
				nullValues={"null"})
	void tesInvalidName(String name, String testName) {
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Collectible(name, "Good", 1965);
		});
		
	}
	
	@ParameterizedTest
	@CsvSource (value = {"null, 'condition is null'", 
				"'', condition is empty", "' ', condition is blank",
				"'test', 'condition is not in possible options'"}, 
				nullValues={"null"})
	void tesInvalidCondition(String condition, String testName) {
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Collectible("test", condition, 1965);
		});
		
	}
	
	@ParameterizedTest
	@CsvSource ({"0, 'year is 0'", "-1, year is negative"})
	void testInvalidYear(int year, String testName) {
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Collectible("Test", "Mint", year);
		});
		
	}
	
	@Test
	void testValidCollectible() {
		Collectible testCollectible = new Collectible("Test", "Mint", 1969);
		
		assertEquals("Test", testCollectible.getName());
		assertEquals("Mint", testCollectible.getCondition());
		assertEquals(1969, testCollectible.getYear());
	}

}
