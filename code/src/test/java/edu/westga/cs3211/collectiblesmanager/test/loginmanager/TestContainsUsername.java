package edu.westga.cs3211.collectiblesmanager.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestContainsUsername {

	@Test
	void testContainsUsername() throws SQLException {
		assertTrue(LoginManager.containsUsername("Garrett"));
	}
	
	@Test 
	void testNotContainsUsername() throws SQLException {
		assertFalse(LoginManager.containsUsername("Shawn"));
	}

}
