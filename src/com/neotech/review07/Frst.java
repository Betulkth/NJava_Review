package com.neotech.review07;

public class Frst {

	public static void main(String[] args) {
		
		Anml a1 = new Anml("Dogie", 3);
		
		a1.sleep();
		a1.displayInfo();
		
		System.out.println("-----------------------");
		
		Wolfi w1 = new Wolfi("Santo", 4);
		w1.sleep();
		w1.displayInfo();
		
		System.out.println("-----------------------");
		
		Foxy f1 = new Foxy("Hans", 4, "brown");
		f1.sleep();
		f1.displayInfo();
		
		System.out.println("-----------------------");
		
		Beary b1 = new Beary("Nadja", 4);
		b1.sleep();
		b1.displayInfo();
		b1.roar();
	}

}
