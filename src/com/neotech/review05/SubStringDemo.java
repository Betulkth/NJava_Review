package com.neotech.review05;

public class SubStringDemo {

	public static void main(String[] args) {
		
		String longStr = "I am very happy today because today is not Monday";
		
		String anotherStr = longStr.substring(5, 8); // 8 is not included
		System.out.println(anotherStr);
		
		System.out.println(longStr.substring(5));
		
		
		System.out.println(longStr);  // -> no change
		
		longStr = longStr.substring(10);  // -> changed
			System.out.println(longStr);  
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
