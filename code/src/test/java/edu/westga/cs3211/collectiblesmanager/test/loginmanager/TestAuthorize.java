package edu.westga.cs3211.collectiblesmanager.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestAuthorize {

	@ParameterizedTest
	@CsvSource (value = {"null, null, 'both null'", "null, 'Kight', 'null username'"
				, "'Steven', null, 'null password'", "'test', 'Kight', 'unknown username'"
				, "'Steven', 'test', 'incorrect password'"}, 
				nullValues={"null"})
	void testInvalidCredentials(String username, String password, String testName) throws SQLException {
		assertFalse(LoginManager.authorize(username, password));
	}
	
	@Test
	void testValidCrednetials() throws SQLException {
		assertTrue(LoginManager.authorize("Jonathan", "Corley"));
	}

}
