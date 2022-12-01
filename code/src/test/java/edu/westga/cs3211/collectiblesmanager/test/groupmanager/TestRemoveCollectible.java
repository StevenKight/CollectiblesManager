package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

class TestRemoveCollectible {

	@BeforeAll
	public static void initialSetup() throws SQLException{
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
	}
	
	@Test
	void test() {
		fail("Not yet implemented");
	}
	
	private void addItems(int amount) throws SQLException {
		
		for (int i = 0; i < amount; i++) {
			
			String name = "Test " + i;
			Collectible add = new Collectible(name, Condition.MINT, 2022);
			GroupManager.addCollectibleToGroup(add, "Test Group Main");
			
		}
		
	}

}
