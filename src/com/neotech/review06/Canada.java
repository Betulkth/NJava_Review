package com.neotech.review06;

public class Canada {
	
	
	
	
	
	
	public static void main(String[] args) {
		
		USA us = new USA();
		System.out.println(us.bestSchool);      //-> PUBLIC.    -> Ayni PROJE icersideler, erisim mevcut
		System.out.println(us.state);	        //-> DEFAULT.   -> Farkli sinif ancak ayni paketten erisim mevcut
		System.out.println(us.mainState);       //-> PROTECTED. -> Farkli sinif ancak ayni paketten erisim mevcut
//		System.out.println(us.capitalCity); 	//-> PRIVATE.   -> farkli siniftan erisim YOK!!
		
		
		System.out.println("--------------------------------");

		System.out.println("Accessing the methods from within Canada");
	
	us.attendNeotech();   // -> PUBLIC              -> Ayni PROJE icersideler, erisim mevcut
	us.playNBA();         // -> PROTECTED / DEFAULT -> Ayni paket icerisindeler, erisim mevcut
//	us.selectPresident(); // -> PRIVATE             -> farkli siniftan erisim YOK!!
	
		
		
	}
	
	
	
	

}
