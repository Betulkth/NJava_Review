package com.neotech.review05;

public class FamilyDemo {

	public static void main(String[] args) {
		
	// I can access static/class variable before I create an object
		FamilyMember.lastName = "Messi";
	
		
		// I cannot access instance variable before I create an object
		// FamilyMember.firstname = "Lionel";
		
	
		// I can access static/class variable before I create an object
		FamilyMember.printFamilyName();
		
		
		// I cannot access instance methods before I create an object
		// FamilyMember.printFullNme();
		
		System.out.println("----------------------------------");
		
		
		FamilyMember member1 = new FamilyMember();
		
		member1.fistname = "Lionel";
		member1.age = 37;
		
		FamilyMember member2 = new FamilyMember();
		member2.fistname = "Antonela";
		member2.age = 35;
		
		member1.printFullName();
		member2.printFullName();
		
		member1.printFamilyName();
		member2.printFamilyName();
		
		System.out.println("--------------------");
		
		// soyadini degistirdik
		FamilyMember.lastName = "Taylor";
		
		member1.printFullName();
		member2.printFullName();
		
		System.out.println("--------------------");
	
		FamilyMember baby = new FamilyMember();
		
		baby.fistname = "Miray";
		baby.age= 0;
		
		baby.printFullName();
		baby.printFullName();
		
		
		
		

	}

}
