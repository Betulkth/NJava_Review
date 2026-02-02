package com.neotech.review06;
/*
 * Homework 1: Write program as a Student class that has instance variables name and address. 
 * Create a constructor that will initialize those variables. 
 * Print name & address of given student using displayInfo method.
 */

/*
 * Homework 3: Write program that have static constructor and observe result.
 */
public class Student20L {
	
	// instance/object variables
	public String name;
	public String adress;
	
	
	// constructor
	Student20L(String name, String address){
		this.name = name;
		this.adress = address;
		
	}
	
	public void DisplayInfo() {
		System.out.println("Name: " + name + " Adress: " + adress);
	}
	
	

	public static void main(String[] args) {
		
		
		Student20L student1 = new Student20L("Betul", "1016 Lead Ave, Albuquerque");
		student1.DisplayInfo();
		

	}

}
