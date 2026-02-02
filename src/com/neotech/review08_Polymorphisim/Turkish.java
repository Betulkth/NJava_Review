package com.neotech.review08_Polymorphisim;

public class Turkish extends Human {

	
	public Turkish (String name) {
		super(name);
	}
	
	public void talk() {
		System.out.println("Turkish language " + name);
	}
	
	public void makeBaklava() {
		System.out.println("Turkish desert: baklava");
	}
	
	
	
	
	
}
