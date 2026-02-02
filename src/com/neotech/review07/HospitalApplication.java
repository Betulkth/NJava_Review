package com.neotech.review07;

public class HospitalApplication {

	public static void main(String[] args) {

		Doctor d1 = new Doctor("Ebru", 110000, "TR842");
		d1.checkUp("Sinem");
		// Ebru Sineme checkup yapiyor

		// These are variables and methods of the child class -> bunlar doktora ait degil
		// d1.dermId = "DMR";
		// d1.applySkinTreatment();
	

		System.out.println("------------------------");

		// Dermatologist d2 = new Dermatologist("Fulya", 95000, "US544");
		// Not possible, because constructors are NOT inherited

		// Creating a Dermatologist with NO initial information
		Dermatologist d3 = new Dermatologist();
		d3.name = "Emrah";
		d3.salary = 150000;
		d3.LicenceId = "US456";
		d3.dermId = "D756";

		d3.checkUp("Ibrahim");
		d3.applySkinTreatment();

		System.out.println("------------------------");

		// Creating a Dermatologist with 4 parameters
		Dermatologist d4 = new Dermatologist("Betul", 200000, "TR206", "US635");
		d4.checkUp("Zoe");
		d4.applySkinTreatment();

	}

}
