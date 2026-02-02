package com.neotech.review06;

public class Person {

	// instance variables
	public String name;
	int age;
	protected int weight;
//	private char gender;
	
	
	// Constructor ne ise yarar?
	// whenever I create a person I wanna do something with it ---> with Constructor
	
	// ne zaman ki paramteresi olan bi constructor olusturduk; o zaman World sinifindaki olusturdugumuz
	// nesneye de paramtere girmemiz gerekiyor
	// ya da arti olarak parametresi olmayan bi const yazmamiz lazim
	
	public Person() {
		
	}
	
	public Person(String pName, int pAge ) {
		
		name = pName;
		age = pAge;
	}
	
	public Person(String name2, int age2, int weight2) {
		
		
		//this() yukaridaki variableslari tekrar yazmak yerine methodu direkt this ile tasidik
		
		this(name2, age2);
//		name = name2;
//		age = age2;
		weight = weight2;
		
		
	}
	
	
	public void displayInfo() {
		System.out.println("Name: " + name + " age: " + age + " weight: " + weight);
	}
	
	// Constructor is a SPECIAL METHOD!
	
	
	
	
	
	
	
	
	
	
}
