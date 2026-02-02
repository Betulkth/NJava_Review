package com.neotech.review07;

public class Forest {

	public static void main(String[] args) {
		
		
		Wolf w = new Wolf("Doug", 3);
		
		w.sleep();
		
		w.displayInfo();
		
		System.out.println("--------------------------");
		
		Fox f = new Fox("Foxie", 4, "brown");
		
		f.sleep();
		f.displayInfo();
		
		
		System.out.println("--------------------------");
		
		Bear b = new Bear("Santo", 4);
		
		b.sleep();
		b.displayInfo();
		
		b.roar();
		

	}

}
