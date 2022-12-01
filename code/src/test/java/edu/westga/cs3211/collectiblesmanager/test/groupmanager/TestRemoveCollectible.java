package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.BaseManager;
import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestRemoveCollectible {
	private static Collection<String> collectibleNames;

	@BeforeAll
	public static void initialSetup() throws SQLException {
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
	}

	@BeforeEach
	public void setupEach() throws SQLException {
		collectibleNames = new ArrayList<String>();
	}

	@AfterEach
	public void undoEach() throws SQLException {

		for (String collectible : collectibleNames) {
			String sql = "DELETE FROM Collectible WHERE collName = '" + collectible + "'";

			try (Connection connection = BaseManager.connectDatabase();
					PreparedStatement stmt = connection.prepareStatement(sql);) {

				stmt.executeUpdate();
			}
		}
	}

	@Test
	void testRemoveOneCollectible() throws SQLException {

		collectibleNames.add("Test One");

		ArrayList<Collectible> actual = (ArrayList<Collectible>) GroupManager.getUserCollection();

		Collectible newCollectible = new Collectible("Test One", Condition.GOOD, 2002);
		GroupManager.addCollectible(newCollectible);

		GroupManager.removeCollectible(newCollectible);

		assertFalse(actual.contains(newCollectible));
	}

}
