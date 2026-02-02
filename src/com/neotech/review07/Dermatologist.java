package com.neotech.review07;

public class Dermatologist extends Doctor {

	/*
	 * Create a Dermatologist constructor with 4 parameters.
       Create an object of Dermatologist in Hospital class
	 */
	
	// sub class a da public yazamayiz. Siniflardan yalnizca biri public olabilir 
	// o da dosya ismi ile eslesmelidir
	
	// Her sub class default constructora sahip olmak zorunda..!!
	// The Constructors are NOT inherited-> constructorslar inheritance edilemez
	
	String dermId;
	
	
	Dermatologist(){
		//super();
		// The default constructor is declared implicitly by the compiler
		// the default super() const is being implicitly called -> dolaylı olarak çağrılıyor
	}
	
	// the constructors are not inherited, you need to make it again
	Dermatologist(String name, int salary, String LicenceId, String dermId){
		//super(); // constructor of doctor default
		super(name, salary, LicenceId);
		
//		super.name = name;
//		super.salary = salary;
//		super.LicenceId = LicenceId;
		this.dermId = dermId;
	}
	
	public void applySkinTreatment() {
		System.out.println("Doctor " + name + " applies skin treatment");
	}
	
	
	
	
}
