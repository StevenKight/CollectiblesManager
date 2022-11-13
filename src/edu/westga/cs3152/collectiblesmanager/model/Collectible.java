package edu.westga.cs3152.collectiblesmanager.model;

import java.util.Collection;

/**
 * Collectible object to store in the database.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class Collectible {
	
	private Collection<String> conditions;
	
	private String name;
	private String condition;
	private int year;
	
	/**
	 * Initializes a new collectible.
	 * 
	 * @pre name != null && !name.isBlank() &&
	 * 		condition != null && !condition.isBlank() &&
	 * 		year > 0
	 * 
	 * @param name
	 * @param condition
	 * @param year
	 */
	public Collectible(String name, String condition, int year) {
		
		this.conditions = LoginManager.getAllowedConditions();
		
		if (name == null) {
			throw new IllegalArgumentException("Name cannot be null.");
		}
		if (name.isBlank()) {
			throw new IllegalArgumentException("Name cannot be blank.");
		}
		if (!this.conditions.contains(condition)) {
			throw new IllegalArgumentException("Condition cannot be null.");
		}
		if (year <= 0) {
			throw new IllegalArgumentException("Year cannot be 0 or less.");
		}
		
		this.name = name;
		this.condition = condition;
		this.year = year;
	}
	
	/*
	 * Gets the name of the collectible.
	 */
	public String getName() {
		return this.name;
	}

	/*
	 * Gets the condition of the collectible.
	 */
	public String getCondition() {
		return this.condition;
	}

	/*
	 * Gets the year of the collectible.
	 */
	public int getYear() {
		return this.year;
	}

	@Override
	public String toString() {
		return this.name + " in " + this.condition + " condition from " + this.year;
	}
	
}
