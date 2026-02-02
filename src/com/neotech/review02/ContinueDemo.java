package com.neotech.review02;

public class ContinueDemo {

	public static void main(String[] args) {
		// I want to celebrate my son birthday from 11 to 20. ( use for loop)
		// but not 13th birthday because we are scared
		
		for(int age = 11; age <= 20; age++) {
			
			
			if(age == 13) {
				continue;
			} System.out.println("Happy birthday! You are " + age + " years old!");
			
		}
		
		System.out.println("-----------------------------------------");
		
		// with while loop
		
		int age2 = 10;
		while(age2 < 20) {
			age2++;
			
			if(age2 == 13) {
				continue;
				
			} System.out.println("Happy birthday! You are " + age2 + " years old!");
			
			
		 }
			
		

	}

}
