package com.neotech.review08_Polymorphisim;


// Every class by default extends the object class

public class Human {

	// fields / variables
	String name; // instance variable

	static String planet; // class variable -> nesne olusturmadan cagirilir

	// default consturctor
	// we can put access modifier in front of the constructor
	public Human() {
		//super(); 
		// biz gorsek de gormesek de default const ile birlikte
		// default super() super constructor da gelir
		System.out.println("A human default constructor.......");
	}
	
	public Human(String name) {
//		super();  // again call the default super constructor
		this(); // -> bunu kullanmak dah mantikliymis
		this.name = name;
	}
	
	public void talk() {
		System.out.println("Talk method from Human class");
	}
	
	

}
