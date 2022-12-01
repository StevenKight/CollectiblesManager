package edu.westga.cs3211.collectiblesmanager.model;

import java.util.ArrayList;
import java.util.Collection;

/**
 * Group class to hold Collectibles
 * 
 * @author Gavin Coppola
 * @version Fall 2022
 *
 */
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
	 * 
	 * @return The name of the group.
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Gets the condition of the collectible.
	 * 
	 * @return A collection of the group's collectibles.
	 */
	public Collection<Collectible> getCollectibles() {
		return this.collectibles;
	}

	/**
	 * Adds a new collectible to the group
	 * 
	 * @param collectible The collectible to add to the group.
	 *
	 */
	public void addCollectible(Collectible collectible) {
		this.collectibles.add(collectible);
	}

	/**
	 * Removes collectible from a group
	 * 
	 * @param collectible collectible to remove
	 */
	public void removeCollectible(Collectible collectible) {
		Collectible remove = null;
		for (Collectible value : this.collectibles) {
			if (value != null && value.equals(collectible)) {
				remove = value;
				break;
			}
		}

		this.collectibles.remove(remove);
	}

	/**
	 * Checks if the group contains the given collectible
	 * 
	 * @param collectible the collectible to check
	 * @return boolean true if it does, false if not
	 */
	public boolean contains(Collectible collectible) {
		return this.collectibles.contains(collectible);
	}

	@Override
	public String toString() {
		return this.name;
	}

}
