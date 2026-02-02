package com.neotech.review04;

import java.util.Scanner;

public class Scanner_2Darray {

	public static void main(String[] args) {

		// ask the user: How many rows do you want in the array
		// ask the user: How many cols do you want in the array

		// print the array

		Scanner input = new Scanner(System.in);

		System.out.println("Please enter how many rows do you want in the array:");
		int rows = input.nextInt();

		System.out.println("Please enter how many columns do you want in the array:");
		int col = input.nextInt();

		// create the array:

		String[][] names = new String[rows][col];

		// fill the array:

		for (int i = 0; i < rows; i++) {

			for (int j = 0; j < col; j++) {
				System.out.println("Please enter a name: ");
				names[i][j] = input.next();
			}

		}

		// print the array
		
		for(String[] row : names) {
			
			for(String element : row) {
				System.out.print(element + " ");
				
			}
			
		} System.out.println();
		
		
		
		
		
		
		
		
		
	}

}
