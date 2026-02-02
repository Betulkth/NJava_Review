package com.neotech.review03;

public class MagicDollarPattern {

	public static void main(String[] args) {
		
		// $$$$$
		// $$$$$
		// $$$$$
		// $$$$$
		
		// 1st silly way:
		System.out.println("$$$$$");
		System.out.println("$$$$$");
		System.out.println("$$$$$");
		System.out.println("$$$$$");
		
		// 2nd silly way:
		for(int i = 1; i<= 4; i++) {
			System.out.print("$$$$$");
		}
		
		System.out.println();
		
		System.out.println("------------------------");
		
		// Serious way:
		                               // $
		for(int i = 1; i<= 4; i++) {   // $  // -> for row
			
			for(int j = 1; j <= 5; j++) { // -> for column
				System.out.print("$");   // $$$$$
			} 
			System.out.println();
			
			
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
