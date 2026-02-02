package com.neotech.review06;

public class USA {
	
	// Access Modifiers
	public String bestSchool   = "Neotech";       // -> PUBLIC. Tum Proje icersinde gorulur. 
	       String state        = "Florida";       // -> DEFAULT. Package icersinde gorulur. 
	protected String mainState = "New York";      // -> PROTECTED. Public modifiere yakin 
	                                              //    ancak sadece Package seviyesinde gorulur.   
	private String capitalCity = "Washington DC"; // -> PRIVATE. Only visible in the Class.
	
	
	// Access Modifiers for Methods
	
	public void attendNeotech() {
		System.out.println("Neotech can be attended from everywhere!");
	}
	
	protected void playNBA(){  //  void playNBA() -> Default Method same with proctected
		System.out.println("Only countries in the same package can join NBA!");
	}
	
	private void selectPresident() {
		System.out.println("The US president can only be selected withing USA");
	}
	
	
	
	public static void main(String[] args) {
		
		USA us = new USA();
		System.out.println("Accessing the variable from within USA");
		
		System.out.println("public -> " + us.bestSchool);   // -> PUBLIC    -> Ayni PROJE icersideler, erisim mevcut
		System.out.println("default -> " + us.state);       // -> DEFAULT   -> Ayni sinif icerisindeler, erisim mevcut
		System.out.println("protected -> " + us.mainState); // -> PROTECTED -> Ayni sinif icerisindeler, erisim mevcut
		System.out.println("private -> " + us.capitalCity); // -> PRIVATE   -> Ayni SINIF icersindeler, erisim MEVCUT.
	
	
		System.out.println("--------------------------------");

		System.out.println("Accessing the methods from within USA");
	
	us.attendNeotech();   // -> PUBLIC     -> Ayni PROJE icersideler, erisim mevcut
	us.playNBA();         // -> PROTECTED / DEFAULT > Ayni sinif icerisindeler, erisim mevcut
	us.selectPresident(); // -> PRIVATE    -> Ayni SINIF icersindeler, erisim MEVCUT.
	
	
	
	
	
	
	
	
	}
	
	
	

}
