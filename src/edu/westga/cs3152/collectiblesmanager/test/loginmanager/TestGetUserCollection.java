package edu.westga.cs3152.collectiblesmanager.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3152.collectiblesmanager.model.Collectible;
import edu.westga.cs3152.collectiblesmanager.model.LoginManager;

class TestGetUserCollection {
	
	@AfterEach
	public void cleanUpEach(){
		LoginManager.loggout();
	}

	@Test
	void testNoCollectibles() throws SQLException {
		LoginManager.authorize("Katie", "Tucker");
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) LoginManager.getUserCollection();
		
		assertEquals(0, actual.size());
	}
	
	@Test
	void testOneCollectibles() throws SQLException {
		LoginManager.authorize("Jonathan", "Corley");
		
		Collectible collectible = new Collectible("Pikachu", "Good", 2014);
		ArrayList<Collectible> expected = new ArrayList<Collectible>();
		expected.add(collectible);
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) LoginManager.getUserCollection();
		
		assertEquals(expected.size(), actual.size());
		
		for(int i = 0; i < expected.size(); i++) {
			Collectible actualCollectible = actual.get(i);
			Collectible expectedCollectible = expected.get(i);
			
			assertEquals(expectedCollectible.getName(), actualCollectible.getName());
			assertEquals(expectedCollectible.getCondition(), actualCollectible.getCondition());
			assertEquals(expectedCollectible.getYear(), actualCollectible.getYear());
		}
	}
	
	@Test
	void testMultipleCollectibles() throws SQLException {
		LoginManager.authorize("Steven", "Kight");

		Collectible collectible1 = new Collectible("Mewtwo", "Mint", 2022);
		Collectible collectible2 = new Collectible("Raichu", "Good", 2017);
		Collectible collectible3 = new Collectible("Pikachu", "Good", 2020);
		
		ArrayList<Collectible> expected = new ArrayList<Collectible>();
		expected.add(collectible1);
		expected.add(collectible2);
		expected.add(collectible3);
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) LoginManager.getUserCollection();
		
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
