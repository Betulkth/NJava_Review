package com.neotech.review08_Abstraction;

public abstract class Human {
	
	String name;
	static String planet;
	
	public Human(String name) {
		this.name = name;
	}
	
	public abstract void talk();  // -> unimplement method
	// Method is declared, but not implemented
	
	
	public void sleep() {
		// implemented method, has a method body
		System.out.println("Every human sleeps the same");
	}

}
