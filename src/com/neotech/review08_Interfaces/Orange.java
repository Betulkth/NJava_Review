package com.neotech.review08_Interfaces;

public class Orange extends Fruit implements Peelable{

	public Orange(String color) {
		super(color);
	} 
	
	public void peel() {
		System.out.println("Orange can peel");
	}
	
	
	
	
	
	
	
}
