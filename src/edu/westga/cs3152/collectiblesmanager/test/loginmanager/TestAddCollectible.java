package edu.westga.cs3152.collectiblesmanager.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3152.collectiblesmanager.model.Collectible;
import edu.westga.cs3152.collectiblesmanager.model.LoginManager;

class TestAddCollectible {
	
	private int collectiblesBefore;
	
	@BeforeAll
	public static void initialSetup() throws SQLException{
		LoginManager.authorize("Jonathan", "Corley");
	}
	
	@BeforeEach
	public void setupEach() throws SQLException{
		collectiblesBefore = LoginManager.getUserCollection().size();
	}

	@Test
	void testAddOneCollectible() throws SQLException {
		
		Collectible newCollectible = new Collectible("No. 1 Trainer", "Good", 2002);
		LoginManager.addCollectible(newCollectible);
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) LoginManager.getUserCollection();
		
		assertEquals(collectiblesBefore +1, actual.size());
		
		int lastIndex = actual.size() - 1;
		this.extracted(newCollectible, actual, lastIndex);
		
	}
	
	@Test
	void testAddMultipleCollectibles() throws SQLException {
		
		Collectible newCollectibleOne = new Collectible("Blastoise", "Mint", 2021);
		Collectible newCollectibleTwo = new Collectible("Charizard", "Bad", 1999);
		Collectible newCollectibleThree = new Collectible("Master’s Key", "Good", 2010);
		LoginManager.addCollectible(newCollectibleOne);
		LoginManager.addCollectible(newCollectibleTwo);
		LoginManager.addCollectible(newCollectibleThree);
		
		ArrayList<Collectible> actual = (ArrayList<Collectible>) LoginManager.getUserCollection();
		
		assertEquals(collectiblesBefore + 3, actual.size());
		
		int lastIndex = actual.size() - 1;
		this.extracted(newCollectibleThree, actual, lastIndex);
		
		lastIndex -= 1;
		this.extracted(newCollectibleTwo, actual, lastIndex);
		
		lastIndex -= 1;
		this.extracted(newCollectibleOne, actual, lastIndex);
		
	}
	
	private void extracted(Collectible newCollectible, ArrayList<Collectible> actual, int lastIndex) {
		assertEquals(newCollectible.getName(), actual.get(lastIndex).getName());
		assertEquals(newCollectible.getCondition(), actual.get(lastIndex).getCondition());
		assertEquals(newCollectible.getYear(), actual.get(lastIndex).getYear());
	}

}
