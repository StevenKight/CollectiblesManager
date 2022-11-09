package edu.westga.cs3152.collectiblesmanager.model;

public class Collectible {
	
	private String name;
	private String condition;
	private int year;
	
	public Collectible(String name, String condition, int year) {
		
		if (name == null) {
			throw new IllegalArgumentException("Name cannot be null.");
		}
		if (name.isBlank()) {
			throw new IllegalArgumentException("Name cannot be blank.");
		}
		if (condition == null) {
			throw new IllegalArgumentException("Condition cannot be null.");
		}
		if (condition.isBlank()) {
			throw new IllegalArgumentException("Condition cannot be blank.");
		}
		
		this.name = name;
		this.condition = condition;
		this.year = year;
	}
	
	@Override
	public String toString() {
		return this.name + " in " + this.condition + " condition from " + this.year;
	}
	
}
