package com.neotech.review08_Polymorphisim;

public class MethodOverloading {

	// method signature = method name + parameters
	// access modifier is NOT part of the signature 
	// return type is NOT part of the signature 
	// Static or non=static is NOT part of the method signature
	
	
	//Polymorphism
			//Method Overloading
			//Compile time Polymorphism/early binding/static binding
			
	public void calculateInterest() {

	}

	public void calculateInterest(int a) {

	}
	
	public void calculateInterest(String a) {

	}
	
	public void calculateInterest(int a, int b) {

	}
	
	public void calculateInterest(double a, double b) {

	}
	
	public void calculateInterest(double a, int b) {

	}
	
	public void calculateInterest(int b, double a ) {

	}
	
	
	
	public static void main(String[] args) {
		
		MethodOverloading mo = new MethodOverloading();
		
		mo.calculateInterest();
		mo.calculateInterest(10);
		mo.calculateInterest("a");
		mo.calculateInterest(4.5, 10);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	

}
