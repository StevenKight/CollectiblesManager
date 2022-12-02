package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
import edu.westga.cs3211.collectiblesmanager.model.Utilities;

class TestGetCollectible {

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
	void testGetOneCollectible() throws SQLException {

		collectibleNames.add("Test One");

		Collectible newCollectibleOne = new Collectible("Test One", Condition.MINT, 2021);
		GroupManager.addCollectible(newCollectibleOne);

		assertEquals(newCollectibleOne, GroupManager.getCollectible(getMaxId()));
	}
	
	private int getMaxId() throws SQLException {
		Collection<Integer> ids = new ArrayList<Integer>();
		try (Connection connection = BaseManager.connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(Utilities.SQLStrings.SELECT_COLLECTIBLE_ID);

			while (rs.next()) {
				ids.add(rs.getInt("ID"));
			}
		}
		
		int max = Integer.MIN_VALUE;
		for (int value : ids) {
			if (value > max) {
				max = value;
			}
		}
		
		return max;
	}

}
