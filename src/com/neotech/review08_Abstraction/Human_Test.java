package com.neotech.review08_Abstraction;

public class Human_Test {
	// HW for hard-working student
			// Create an array of 5 Humans, and fill it.
			// Iterate the array with an enhanced for loop
			// execute the talk and sleep method for all of them
	public static void main(String[] args) {
		
		
		// we cannot create an object from an abstract class
		// human h1 = new Human();
		
		Albanian a1 = new Albanian("ellion");
		
		
		Human h1 = new Albanian("Ellion");
		
		// up-casting and down-casting
		// can ONLY be done because of inheritance 
		
		Turkish t1 = new Turkish("betul");
		
		Human h2 = new Turkish("Sinem");
		
		Human[] countries = {a1, h1, t1, h2};		
		
		for(Human el : countries) {
			
			el.talk();
			el.sleep();
		//	el.albanianDance()
		//	el.makeBaklava()
		}
		

	}

}
