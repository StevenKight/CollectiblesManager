package edu.westga.cs3211.collectiblesmanager.test.groupmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3211.collectiblesmanager.model.Collectible;
import edu.westga.cs3211.collectiblesmanager.model.Condition;
import edu.westga.cs3211.collectiblesmanager.model.GroupManager;
import edu.westga.cs3211.collectiblesmanager.model.LoginManager;

/**
 *  Tests for get user run on base database
 *  with 3 collectibles in Steven's user
 *  and 1 in Dr. Corley's user and none in Katie's.
 *  
 *  Those being Mewtwo, Raichu, and Pikachu for Steven
 *  and Pikachu for Dr. Corley.
 */
class TestGetUserCollection {
	
	@AfterEach
	public void cleanUpEach(){
		LoginManager.loggout();
	}

	@Test
	void testNoCollectibles() throws SQLException {
		LoginManager.authorize("Anja", "Remshagen");
		GroupManager.getUserGroups();
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) GroupManager.getUserCollection();
		
		assertEquals(0, actual.size());
	}
	
	@Test
	void testOneCollectibles() throws SQLException {
		LoginManager.authorize("Jonathan", "Corley");
		GroupManager.getUserGroups();
		
		Collectible collectible = new Collectible("Pikachu", Condition.GOOD, 2020);
		ArrayList<Collectible> expected = new ArrayList<Collectible>();
		expected.add(collectible);
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) GroupManager.getUserCollection();
		
		this.runAssertStep(expected, actual);
	}
	
	@Test
	void testMultipleCollectibles() throws SQLException {
		LoginManager.authorize("Steven", "Kight");
		GroupManager.getUserGroups();

		Collectible collectible1 = new Collectible("Mewtwo", Condition.MINT, 2017);
		Collectible collectible2 = new Collectible("Raichu", Condition.GOOD, 2017);
		Collectible collectible3 = new Collectible("Pikachu", Condition.GOOD, 2014);
		
		ArrayList<Collectible> expected = new ArrayList<Collectible>();
		expected.add(collectible1);
		expected.add(collectible2);
		expected.add(collectible3);
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) GroupManager.getUserCollection();
		
		this.runAssertStep(expected, actual);
		
	}
	
	private void runAssertStep(ArrayList<Collectible> expected, ArrayList<Collectible> actual) {
		assertEquals(expected.size(), actual.size());
		
		for(int i = 0; i < expected.size(); i++) {
			Collectible actualCollectible = actual.get(i);
			Collectible expectedCollectible = expected.get(i);
			
			assertEquals(expectedCollectible.getName(), actualCollectible.getName());
			assertEquals(expectedCollectible.getCondition(), actualCollectible.getCondition());
			assertEquals(expectedCollectible.getYear(), actualCollectible.getYear());
		}
	}

}
