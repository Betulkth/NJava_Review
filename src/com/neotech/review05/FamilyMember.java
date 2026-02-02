package com.neotech.review05;

public class FamilyMember {

	String fistname; //instance variable, belongs to the instance/object
	static String lastName; //static/class variable, belongs to the class
	int age; //instance variable
	
	
	// with non-static methods, you can access all the variables
	void printFullName() {
		System.out.println("Full name is: " + fistname + " " + lastName);
	}
	
	
	static void printFamilyName() {
		System.out.println("Full name is: " + lastName);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
