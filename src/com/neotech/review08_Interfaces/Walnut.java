package com.neotech.review08_Interfaces;



// in java we dont allow multiple inheritance
// in java we achieve multiple inheritance through interface
public class Walnut extends Fruit implements Crackable {

	public Walnut(String color) {
		super(color);
		
	}

	@Override
	public void Crack() {
		System.out.println("Cracking the Walnut");
		
	}

	
}
