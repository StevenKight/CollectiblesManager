package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.BaseManager;
import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;
import edu.westga.cs3211.collectiblesmanager.model.Utilities;

class TestRemoveCollectible {

	private ArrayList<Collectible> collectibles;
	private int sizeBefore;
	
	@BeforeAll
	public static void initialSetup() throws SQLException{
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
	}
	
	@BeforeEach
	public void setupEach() throws SQLException{
		this.collectibles = new ArrayList<Collectible>();
		this.sizeBefore = GroupManager.getUserCollection().size();
	}
	
	@Test
	void testRemoveOneCollectible() throws SQLException {
		this.addItems(1);
		
		for (Collectible toRemove : this.collectibles) {
			GroupManager.removeCollectible(toRemove);
		}
		
		assertEquals(this.sizeBefore, GroupManager.getUserCollection().size());
	}
	
	@Test
	void testRemoveMultipleCollectible() throws SQLException {
		this.addItems(3);
		
		for (Collectible toRemove : this.collectibles) {
			GroupManager.removeCollectible(toRemove);
		}
		
		assertEquals(this.sizeBefore, GroupManager.getUserCollection().size());
	}
	
	// TODO False tests
	
	private void addItems(int amount) throws SQLException {
		
		for (int i = 0; i < amount; i++) {
			
			String name = "Test " + i;
			Collectible add = new Collectible(name, Condition.MINT, 2022);
			add.setID(getNextId());
			
			this.collectibles.add(add);
			GroupManager.addCollectible(add);
			
		}
		
	}
	
	private int getNextId() throws SQLException {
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
		
		return max + 1;
	}

}
