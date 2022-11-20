package edu.westga.cs3211.collectiblesmanager.model;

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
	 * @pre name != null && !name.isBlank() && condition != null &&
	 *      !condition.isBlank() && year > 0
	 * 
	 * @param name
	 * @param condition
	 * @param year
	 */
	public Collectible(String name, String condition, int year) {

		this.conditions = LoginManager.getAllowedConditions();

		if (name == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_NAME);
		}
		if (name.isBlank()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_NAME);
		}
		if (!this.conditions.contains(condition)) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_CONDITION);
		}
		if (year <= 0) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.LOWER_BOUND_YEAR);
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
