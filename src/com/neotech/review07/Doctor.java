package com.neotech.review07;

public class Doctor {

	/* OOP
	 * 1. Inheritance
	 * 2. Polymorphism
	 * 3. Abstraction
	 * 4. Encapsulation
	 */
	
	
	String name;
	int salary;
	String LicenceId;

	// every class in Java is extending the Object Class
	// Object class is the father of the Java, Yani doctor() default constructor da super() e sahip
		
	Doctor(){
		
	}
	
	
	Doctor(String name, int salary, String LicenceId) {
		this.name = name;
		this.salary = salary;
		this.LicenceId = LicenceId;    //eger isimler ayni ise this kullaniyoruz.
		                               // degilse sorun yok java otomatikman koyuyor
	}
	
	public void checkUp(String name) { // String name -> patient name: parametre ismi
		System.out.println("Doktor: " + this.name + " makes a checkup on " + name);
	}                                   // name: local variable
	                                    // doktoru isaret ediyoruz
	
	
	
}



