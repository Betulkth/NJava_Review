package com.neotech.review02;

import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		
		// Ask the user to enter a positive number and add it to the total
		// He should enter -1 to stop
		// -1 will not be added to the total

		
		Scanner input = new Scanner(System.in);
				
		int num = 0;
		int total = 0;
		
		System.out.println("Please enter a positive number, for Stop enter '-1' ");
		num = input.nextInt();
		
//		while(num != -1) {
//			total += num;
//			
//			System.out.println("Please enter a positive number, for Stop enter '-1' ");
//			num = input.nextInt();
//			
//		}
//		System.out.println("Total= " + total);
		
		System.out.println("----------------------------");
		
		do {
		System.out.println("Please enter a positive number! To STOP enter -1");
		num = input.nextInt();

		if (num != -1) {
			total += num;
		}
	} while (num != -1);
	
	System.out.println("Total=" + total);
		
		
		
		System.out.println("----------------------------");
		
		// 1st iteration -> 1. initialization; 2. check the condition
				// Next iterations -> 1. incrementing; 2. check the condition
		
		System.out.println("Please enter a positive number, for Stop enter '-1' ");
		
		num = input.nextInt();
		
		for( ; num!= -1;  ) {
			total += num;
			
			System.out.println("Please enter a positive number, for Stop enter '-1' ");
			num = input.nextInt();
		}
		
		System.out.println("Total= " + total);
		
		
		}
	}	
		



