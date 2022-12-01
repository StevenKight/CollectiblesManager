package edu.westga.cs3211.collectiblesmanager.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.westga.cs3211.collectiblesmanager.model.BaseManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestCreateAccount {
	
	@AfterEach
	void removeUser() throws SQLException {
		String sql = "DELETE FROM Users WHERE username = 'TestUser'";
		try (Connection connection = BaseManager.connectDatabase();
                PreparedStatement stmt = connection.prepareStatement(sql);) {

            	stmt.executeUpdate();
		}
	}
	
	@Test
	void testValidInput() throws SQLException {
		assertTrue( LoginManager.createAccount("TestUser", "Testpass"));
	}

	@ParameterizedTest
	@CsvSource ({"'', 'password'", "'Garrett' , 'password", "'TestUserName', ''"})
	void testInvalidInput(String user, String pass) throws SQLException {
		assertFalse(LoginManager.createAccount(user, pass));
	}
}
