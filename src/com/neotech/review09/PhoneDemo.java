package com.neotech.review09;

public class PhoneDemo {

	public static void main(String[] args) {
		
		Phone p = new Phone("S1234", "Samsung", "123456789");
	
		p.displayInfo();
		
		// can we chance the variable? if it has public modifier -> YES 
		// if it has PRIVATE -> NO we can not except we use get&set method

//		p.password = "abc";
		
		System.out.println(p.getSerialNumber("pass@12"));
	
		
		// artik private degiskenlere deger atamak istiyorsak
		// set methodunu kullanacagiz
		
		// cond saglanmadigi icin const daki serial numberi yazdiracak
		p.setSerialNumber("Betul");
		p.displayInfo(); // Did NOT change
		
		// cond saglandigi icin serial number : betulll olucak
		p.setSerialNumber("Betulll");
		p.displayInfo();
		
		System.out.println("-------------------");
		
		System.out.println(p.getBrand());
		
		//we cannot change the brand
		// because there is NO setter method
		// p.getBrand("Apple")
		
		
		System.out.println("-------------------");
		// password is hidden. NO Getter or Setter method is provided
		
		p.setPassword("pass@123", "pass@123");
		System.out.println(p.getPassword());
		
		
		
		
		
		
	}

}
