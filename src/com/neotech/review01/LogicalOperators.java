package com.neotech.review01;

import java.util.Scanner;

public class LogicalOperators {
	public static void main(String[] args) {
		
		
		// Ask to the user about gender, are they rich?
		// If you are a boy 
		// +If you are rich -- Buy a Ferrari
		// otherwise -- Play soccer

		// If you are a girl
		// +If you are rich -- Buy a LV bag
		// otherwise -- Read a book

		// If you are none
		// Invalid gender
		
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("Please enter your Gender: (M/F)");
		char gender = input.next().charAt(0);
		
		System.out.println("Are you rich? (True/False");
		boolean welthy = input.nextBoolean();
		
		
		if(gender == 'M' && welthy) {
			System.out.println("Buy a ferrari"); 
				
			} else if (gender == 'M' && !welthy) {
				System.out.println("Play soccer");
				
			} else if (gender == 'F' && welthy) {
				System.out.println("Buy a LV bag");
				
			} else if (gender == 'F' && !welthy) {
				System.out.println("Read a book");
				
			} else {
				System.out.println("Invalid gender");
			}
			
		input.close();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
