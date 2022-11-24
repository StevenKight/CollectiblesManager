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

	private int id;
	private String name;
	private String condition;
	private int year;

	/**
	 * Initializes a new collectible.
	 * 
	 * @pre name != null && !name.isBlank() && condition != null &&
	 *      !condition.isBlank() && year > 0
	 * 
	 * @param name      name of Collectible
	 * @param condition condition of Collectible
	 * @param year      year of Collectible
	 */

	public Collectible(String name, String condition, int year) {

		this.conditions = GroupManager.getAllowedConditions();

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

	/**
	 * Gets the name of the collectible.
	 * 
	 * @return String the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Gets the condition of the collectible.
	 * 
	 * @return String the condition
	 */
	public String getCondition() {
		return this.condition;
	}

	/**
	 * Gets the year of the collectible.
	 * 
	 * @return int the year
	 */
	public int getYear() {
		return this.year;
	}

	/**
	 * Gets the id
	 * 
	 * @return int the id
	 */
	public int getID() {
		return this.id;
	}

	/**
	 * Sets the id of the collectible
	 * 
	 * @param iD the id of the collectible
	 */
	public void setID(int iD) {
		this.id = iD;
	}

	@Override
	public String toString() {
		return this.name + " in " + this.condition + " condition from " + this.year;
	}

	@Override
	public boolean equals(Object object) {
		Collectible collectible = (Collectible) object;

		try {
			return this.name.equals(collectible.getName()) && this.condition.equals(collectible.getCondition())
					&& this.year == collectible.getYear();
		} catch (Exception exception) {
			return false;
		}
	}

	@Override
	public int hashCode() {
		return this.id;
	}
}
