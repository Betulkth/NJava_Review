package com.neotech.review07;

//Create 3 classes inheriting Animal class

//Wolf, Fox, Bear
//Wolf does not have any extra variables or methods
//Fox has a String furColor
//Bear has a roar() method
//Create a class Forest where you create 1 animal from each type (with all of their information)

public class Anml {

	String name;
	int leg;

	Anml() {

	}

	Anml(String name, int leg) {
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

class Wolfi extends Anml {

	Wolfi() {

	}
// eger ekstra ozellik yoksa bile parent sinif const yazilir.!!
	// 1st way
	Wolfi(String name, int leg) {
		this.name = name;
		this.leg = leg;
	}

}

class Foxy extends Anml {

	String furColor;

	Foxy() {

	}

	// kisa yol
	Foxy(String name, int leg, String furColor) {
		super(name, leg);
		this.furColor = furColor;
	}

}

class Beary extends Anml{
	
	// eger ekstra ozellik yoksa bile parent sinif const yazilir.!!
	// 2nd way
	Beary(String name, int leg){
		super(name,leg);
		
	}
	
	
	
	public void roar() {
		System.out.println("All bears roar");
		System.out.println("your husband loves you sooooo much <3");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}











