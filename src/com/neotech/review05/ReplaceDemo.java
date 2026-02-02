package com.neotech.review05;

public class ReplaceDemo {

	public static void main(String[] args) {

		String longStr = "I am very happy today because today is not Monday";

		String anotherStr = longStr.replace('a', 'e');
		System.out.println(anotherStr);
		
		
		anotherStr = longStr.replace("today", "tomorrow");
		System.out.println(anotherStr);
		
		
		System.out.println("---------------------------");
		
		anotherStr = longStr.replaceAll("[a-z]", "*"); //[a-zA-Z]  [az] -> sadece bu iki harfi alir
		System.out.println(anotherStr);
		
		String ssn = "492-73-4156";
		String newSSN = ssn.replaceAll("[0-9]", "*");
		System.out.println(newSSN);
		
		System.out.println("Let's remove the dashes from ssn");
		
		String anotherSSN = ssn.replaceAll("-", ""); // eger bir aralik[] belirtmiyorsan replaceall kullanmana gerek yok
		System.out.println(anotherSSN);
		
		
		
		
	}

}
