package edu.westga.cs3211.collectiblesmanager.model;

import java.util.ArrayList;
import java.util.Collection;

public class Group {

	private String name;
	private Collection<Collectible> collectibles;
	
	/**
	 * Initializes a new collectible.
	 * 
	 * @pre name != null && !name.isBlank()
	 * 
	 * @param name The name of the group
	 */
	public Group(String name) {

		if (name == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_NAME);
		}
		if (name.isBlank()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_NAME);
		}
		

		this.name = name;
		this.collectibles = new ArrayList<Collectible>();
	}

	/**
	 * Gets the name of the collectible.
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Gets the condition of the collectible.
	 */
	public Collection<Collectible> getCollectibles() {
		return this.collectibles;
	}
	
	/**
	 * Adds a new collectible to the group
	 *
	 */
	public void addCollectible(Collectible collectible) {
		this.collectibles.add(collectible);
	}
	
	@Override
	public String toString() {
		return this.name;
	}
	
}
