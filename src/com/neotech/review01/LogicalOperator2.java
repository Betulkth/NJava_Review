package com.neotech.review01;

import java.util.Scanner;

public class LogicalOperator2 {

	public static void main(String[] args) {
		
		
		System.out.println("Please enter your Gender: (F/M) ");
		
		Scanner input = new Scanner(System.in);
		
	    char gender = input.next().charAt(0);
	    
	    System.out.println("Are you rich? (True/False)");
		boolean rich = input.nextBoolean();
		
		
		if(gender == 'F' || gender == 'f') {
			System.out.println("Understood");
			
			if(rich) {
				System.out.println("Buy a LV bag");
			} else {
				System.out.println("Read a book");	
			}
		}	
			
			
		else if (gender == 'M' || gender == 'm') {
			System.out.println("Understood");
			if(rich) {
				System.out.println("Buy a ferrari");
			} else {
				System.out.println("Play soccer");
			}
			
		}	else {
			System.out.println("Invalid gender");
		}
			
		input.close();	
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
