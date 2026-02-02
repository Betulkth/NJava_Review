package com.neotech.review08_Polymorphisim;

public class American extends Human{

	String SSN;
	
	public American(String name,String SSN ) {
		super(name);
		this.SSN = SSN;
	}
	
	public void talk() {
		System.out.println("American Language" + name + SSN);
	}
	
	
	
	
	
	
	
	
}
