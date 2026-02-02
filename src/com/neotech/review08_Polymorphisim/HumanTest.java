package com.neotech.review08_Polymorphisim;

public class HumanTest {

	public static void main(String[] args) {
		

		// static variable for everyone
		Human.planet = "Earth";
		
		
		Human h1 = new Human();

		System.out.println(h1.name + " lives on the planet: " + Human.planet);

		System.out.println("----------------------");

		Human h2 = new Human("Betul");


		System.out.println(h2.name + " lives on the planet: " + Human.planet);

		System.out.println("----------------------");

		h2.planet = "Mars"; // -> h2 dersek herkes icin planet Mars olur
		Human.planet = "Mars";

		System.out.println(h2.name + " lives on the planet: " + Human.planet);

		System.out.println("----------------------");

		System.out.println("----------------------");
		// declaring a variable of type human
		Human h3;

		h3 = new Human();

		// creating an Albanian object and assignin to h3
		h3 = new Albanian("Max"); // upcasting

		System.out.println(h3.name + " lives on the planet: " + Human.planet);

		System.out.println("----------------------");

		Human h4 = new Turkish("Asli");
		// upcasting automatically
		
		Turkish h5 = new Turkish("Ellion");

		h1.talk();

		h2.talk();

		h3.talk();
//		h3.albanianDance  -> human sinifi bu methoda sahip degil
		
		h4.talk();
		
		h5.talk();
		h5.makeBaklava();
		
		American h6 = new American("Madi", "A123");
		
		Human h7 = new American("Susan", "A123");
		
		
		h6.talk();
	
		
		h7.talk();
//		h7.SSN   will not work
		
		System.out.println("````````````");
		
		Human[] country = {h1, h2, h3, h4, h5, h6, h7};
		
		for(Human el : country) {
			el.talk();
			
		}
		System.out.println("````````````");

		//Polymorphism
		//Method Overriding
		//Run time Polymorphism/late binding/dynamic binding
	
	
		// this is a safe way to down-cast
		if(h3 instanceof Albanian) {
		
			// can cast/convert into Albanian
			Albanian alb = (Albanian)h3;
			
	}
	
	
	
	}

}
