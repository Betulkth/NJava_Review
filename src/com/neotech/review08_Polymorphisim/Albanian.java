package com.neotech.review08_Polymorphisim;

public class Albanian extends Human {

	// Human sinifindaki constructorlar inherit edilemez
	// Albanian sinifi sadece kendi default const sahip
	Albanian(){
		
	}
	
	public Albanian (String name) {
		super("Sinem"); // icine isim yazmazsam default human const cagirir
		// icine isim koyarsak parameter human cons i cagirir
	}
	
	public void talk() {
		System.out.println("Albanian language " + name);
	}
	
	public void albanianDance() {
		System.out.println("Dancing Albanian");
	}
	
}
