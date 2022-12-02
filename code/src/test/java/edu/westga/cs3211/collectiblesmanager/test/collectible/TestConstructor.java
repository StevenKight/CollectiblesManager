package edu.westga.cs3211.collectiblesmanager.test.collectible;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;

class TestConstructor {

	@ParameterizedTest
	@CsvSource(value = { "null, 'name is null'", "'', name is empty", "' ', name is blank" }, nullValues = { "null" })
	void tesInvalidName(String name, String testName) {

		assertThrows(IllegalArgumentException.class, () -> {
			new Collectible(name, Condition.GOOD, 1965);
		});

	}

	@ParameterizedTest
	@CsvSource(value = { "'', condition is empty", "' ', condition is blank",
			"'test', 'condition is not in possible options'" }, nullValues = { "null" })
	void tesInvalidCondition(String condition, String testName) {

		assertThrows(IllegalArgumentException.class, () -> {
			new Collectible("test", Condition.valueOf(condition), 1965);
		});
	}
	
	@Test
	void testNullCondition() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Collectible("test", null, 1965);
		});
	}

	@ParameterizedTest
	@CsvSource({ "0, 'year is 0'", "-1, year is negative" })
	void testInvalidYear(int year, String testName) {

		assertThrows(IllegalArgumentException.class, () -> {
			new Collectible("Test", Condition.MINT, year);
		});

	}

	@Test
	void testValidCollectible() {
		Collectible testCollectible = new Collectible("Test", Condition.MINT, 1969);

		assertEquals("Test", testCollectible.getName());
		assertEquals(Condition.MINT, testCollectible.getCondition());
		assertEquals(1969, testCollectible.getYear());
	}

}
