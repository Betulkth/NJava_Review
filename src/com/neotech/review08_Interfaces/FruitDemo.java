package com.neotech.review08_Interfaces;

public class FruitDemo {

	public static void main(String[] args) {

		// Fruit: 1
		Fruit f = new Fruit("Green");

		// 2
		Fruit f1 = new Apple("Green"); // up-casting

		// 3
		Fruit f3 = new Orange("Green");

		// 4
		Fruit f4 = new Walnut("Green");

		System.out.println("-------------------");

		Apple a = new Apple("red");

		a.peel();
		a.wash();

		Orange o = new Orange("Yellow");

		o.peel();

		Walnut w = new Walnut("brown");

		w.Crack();

		

		System.out.println("-------------------");

		// Task 2
		// Create an array of Peelable with 3 elements, one apple and two oranges
		// Iterate the array and execute the peel() method
		// Try to execute wash() method???

		Peelable pp1 = new Apple("Black");

		pp1.peel();
		// pp1.wash();

		Peelable pp2 = new Orange("Black");

		pp2.peel();

		Peelable pp3 = new Orange("Black");

		pp3.peel();

		Crackable cc1 = new Walnut("Black");

		cc1.Crack();

		Washable ww1 = new Apple("Black");

		ww1.wash();
		
		System.out.println("-------------------");
		
		Peelable[] peel = {pp1, pp2, pp3};
		
		for(Peelable el : peel) {
			
			el.peel();
		}
		
		System.out.println();
		
		System.out.println("-------------------");

		Apple a2 = (Apple) f1; // down-casting

		a2.wash();
		a2.peel();

		// interface den nesne olusturuyoruz
		Peelable p2 = new Apple("Yellow");

		p2.peel();

		Apple a3 = (Apple) p2;

		a3.wash();

	}

}
