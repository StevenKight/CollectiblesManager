package edu.westga.cs3211.collectiblesmanager.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Condition Enum
 * 
 * @author Gavin Coppola
 * @version Fall 2022
 *
 */
public enum Condition {
	MINT("Mint"), GOOD("Good"), BAD("Bad");

	private static final Map<String, Condition> MAP = new HashMap<>(values().length, 1);

	static {
		for (Condition condition : values()) {
			MAP.put(condition.value, condition);
		}
	}

	private String value;

	/**
	 * Constructor for Condition
	 * 
	 * @param condition the value of the condition
	 */
	Condition(String condition) {
		this.value = condition;
	}

	/**
	 * Getter for the value
	 * 
	 * @return String the value of the condition
	 */
	public String getValue() {
		return this.value;
	}

	/**
	 * Replaces Value of
	 * 
	 * @param name name of condition
	 * @return Condition the condition
	 */
	public static Condition of(String name) {
		Condition result = MAP.get(name);
		if (result == null) {
			throw new IllegalArgumentException("Invalid category name: " + name);
		}
		return result;
	}

}
