package edu.westga.cs3211.collectiblesmanager.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.BaseManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestCreateAccount {
	
	@Test
	void testValidInput() throws SQLException {
		assertTrue( LoginManager.createAccount("TestUser", "Testpass"));
		String sql = "DELETE FROM Users WHERE username = 'TestUser'";
		try (Connection connection = BaseManager.connectDatabase();
                PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.executeUpdate();
        }
	}

}
