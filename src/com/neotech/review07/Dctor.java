package com.neotech.review07;

public class Dctor {

	String name;
	int salary;
	String Licence;

	Dctor(){
		
	}
	Dctor(String name, int salary, String Licence) {
		this.name = name;
		this.salary = salary;
		this.Licence = Licence;
	}

	public void chekUp(String name) {
		System.out.println("Doctor: " + this.name + " makes a check up on " + name);
	}

	
	public static void main(String[] args) {
		
		Dctor d1 = new Dctor();
		Dctor d2 = new Dctor("Betul", 200000, "TR234");
		
		d2.chekUp("Max");
		
		System.out.println("----------------");
		
		
		Dermatolog d3 = new Dermatolog();
		
		// Creating a Dermatologist with NO initial information
//		Dermatolog d4 = new Dermatolog();
//		d4.name = "Sinem";
//		d4.salary = 200000;
//		d4.Licence = "US456";
//		d4.dermId = "DRM23";
//		
//		d4.chekUp("Enes");
//		d4.dermaTheraphy();
//		
		System.out.println("------------------------");
		
		// Creating a Dermatologist with 4 parameters
		
		Dermatolog d5 = new Dermatolog("Asli", 200000,"TR206", "US635", "nafdgsdfg" );
		
		d5.chekUp("Nisan");
		d5.dermaTheraphy();
		
	}
	
	

	
	
}
	
	class Dermatolog extends Dctor {

		String dermId;
		String patientName;
		
		Dermatolog() {
         this("SINEMIN BESTI", 200000,"TR206", "US635", "nafdgsdfg");
		}

		// 1st way: -> uzun yol
//		Dermatolog(String name, int salary, String Licence, String dermId) {
//			super.name = name;
//			super.salary = salary;
//			super.Licence = Licence;
//			this.dermId = dermId;
//
//		}
		
		// 2nd way: -> kisa yol
		
		Dermatolog(String name, int salary, String Licence, String dermaId, String patientName){
			super(name, salary, Licence);
			this.dermId = dermaId;
			this.patientName = patientName;
			
			
		}
		
	public void dermaTheraphy () {
		System.out.println(name + " makes derma therapy");
	}
		
	}


