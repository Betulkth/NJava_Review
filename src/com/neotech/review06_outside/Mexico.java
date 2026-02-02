package com.neotech.review06_outside;

import com.neotech.review06.USA;

public class Mexico {

	
	public static void main(String[] args) {
		
		USA us = new USA();  // import etmemiz lazim!!! Cunku farkli paket icerisindeler
		
		System.out.println(us.bestSchool);   //-> PUBLIC    -> Ayni PROJE icersideler, erisim mevcut
//		System.out.println(us.state);	     //-> DEFAULT   -> farkli paketten erisim yok
//		System.out.println(us.mainState);    //-> PROTECTED -> farkli paketten erisim yok
//		System.out.println(us.capitalCity);  //-> PRIVATE   -> farkli siniftan erisim YOK!!
		
		System.out.println("--------------------------------");

		System.out.println("Accessing the methods from within Mexico");
	
	us.attendNeotech();   // -> PUBLIC              -> Ayni PROJE icersideler, erisim mevcut
//	us.playNBA();         // -> PROTECTED / DEFAULT -> farkli paketten erisim yok
//	us.selectPresident(); // -> PRIVATE             -> farkli siniftan erisim YOK!!
		 
		
		
		
	}
}
