package com.neotech.review07;

//Create 3 classes inheriting Animal class

//Wolf, Fox, Bear
//Wolf does not have any extra variables or methods
//Fox has a String furColor
//Bear has a roar() method
//Create a class Forest where you create 1 animal from each type (with all of their information)

// Base/Super/Parent class
public class Animal {

	String name;
	int leg;

	Animal(String name, int leg) {
		this.name = name;
		this.leg = leg;
	}

	public void sleep() {
		System.out.println("All animals sleep");
	}

	public void displayInfo() {
		System.out.println(name + " has " + leg + " legs");
	}

}

// Derived/Sub/Child class
class Wolf extends Animal {
	// parent sinifinda default const olmadi zaman:

	public Wolf(String name, int leg) {
		super(name, leg); // yukarida default const olmadigi icin hata aliyoruz. parametere girerek hata
							// duzelir
	}

}
 class Fox extends Animal{
	 
	 String furColor;

	 
	 // first way
//	  Fox (String name, int leg, String furColor) {
//		 
//		 super.name = name;
//		 super.leg = leg;
//		 this.furColor = furColor;
	 
	 // second way
	 Fox(String name, int leg, String furColor){
		 super(name, leg);
		 this.furColor = furColor;
	 }
	 
	 
		 
		 
	 }
	 
	 
class Bear extends Animal{
	
	Bear(String name, int leg){
		 super(name, leg);
	}
		 
	
	public void roar() {
		System.out.println("All bears roar");
	}
	
	
	
	
	
	
}	 
	 
	 
	 
	 
	 
	 
 















