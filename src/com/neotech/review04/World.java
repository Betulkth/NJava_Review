package com.neotech.review04;

public class World {

	public static void main(String[] args) {
		
		Baby baby1 = new Baby();
		
		baby1.name = "Daisy";
		baby1.hairColor = "Black";
		baby1.gender = 'F';
		baby1.weight = 17;
		
		System.out.println("The baby name is: " + baby1.name + ", " + "hair color is: " + baby1.hairColor 
				+ ", " + "gender is: " + baby1.gender + ", " + "its weigth is: " + baby1.weight);
		
		baby1.talk();
		baby1.eat();
		baby1.cry();
		baby1.displayInformation();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
