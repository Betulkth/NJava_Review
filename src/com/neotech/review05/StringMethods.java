package com.neotech.review05;

public class StringMethods {

	public static void main(String[] args) {

		String str = "Pershendetje";

		System.out.println(str.length());

		System.out.println(str.isEmpty());
		
		System.out.println(str.toLowerCase());
		
		System.out.println(str.toUpperCase());
		
		System.out.println(str); // the original has not chance
		
		boolean equal =  str.equals("PERSHENDETJE");
		System.out.println(equal);
		
		str.equalsIgnoreCase("PERSHENDETJE");
		
		System.out.println(str.equalsIgnoreCase("PERSHENDETJE"));
		
		System.out.println("------------------------------");
		
		System.out.println(str.contains("sh"));  // only for lowercase compairing
		
		System.out.println(str.contains("SH".toLowerCase()));
		
		boolean start = str.startsWith("p");
			System.out.println(start);
		
		System.out.println(str.endsWith("je"));
		
		System.out.println("------------------------------");
		
		String name = "Risha" + "-" + "Tan";
		
		String name2 = "Risha".concat("-").concat("Tan");  // Method chaining  
		System.out.println(name2);
		
		String name3 = "Risha".toUpperCase().concat("-");
		System.out.println(name3);
		
	//	System.out.println("Risha".length().concat("Tan"));  int + string length olmaz -> compile error
		
		System.out.println("Risha".concat("Tan").length());   // string.length olur
		
		
		System.out.println("------------------------------");

		String str2 = "        Elma   is   happy"; // sadece bas ve sondaki bolsuklari siler
		
		System.out.println(str2.trim());
		
		System.out.println(str2.trim().length());
		
		System.out.println(str2.length());  // bu farkli. bosluklari da aliyor
		
		
		System.out.println("------------------------------");

		String str3 = "Bunmi is very smart";
		char letter = str3.charAt(2);
		System.out.println(letter);
		
		System.out.println(str3.charAt(2));  // -> returns char
		
		
		
		System.out.println(str3.indexOf("m"));  // -> returns int
		
		// what if there is multiple m?
		
		System.out.println(str3.indexOf('e', 5));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
