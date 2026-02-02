package com.neotech.review04;

import java.util.Arrays; // Array import

public class PrintArray {

	public static void main(String[] args) {

		int[] number = { 5, 2, 9, -1, 23, 91 }; // numaralar: elements

//	print -> 	System.out.println(number); //error

		// for printing: for-enhanced loop

		for (int element : number) {
			System.out.print(element + ", ");
		}
		System.out.println();

		System.out.println("---------------------------------------------------");

		// normal for loop

		for (int i = 0; i < number.length; i++) {
			System.out.println(number[i] + " ");
		}

		System.out.println("---------------------------------------------------");

		System.out.println(Arrays.toString(number)); // numberi string formatina donusturuyor

		// 2D Dimentional Array

		int[][] num2 = {

				// col col col
				{ 5, 1, 3 }, // row // Array of integers - 1D Array
				{ 9, -1, 6 }, // row
				{ 2, 0, 7 }, // row
				{ 8, 3, 4 } // row
		};

		System.out.println(num2[1][2]); // tek bir elementi yazdirmak
// how to get the row with index 2
		
		int[] row2 = num2[2];
		
		System.out.println(Arrays.toString(row2)); // Arrays.toString(num2[2])


		// itirate
		// Nested enhanced Loop

		for (int[] row : num2) { // Array of integers

			for (int element : row) { // the first element from the 1Darray
				System.out.print(element + " ");
			}
			System.out.println(); // every after row go to another line
		}

		System.out.println("----------------------------------------");

		
		// second way: normal for loop

		for (int[] row : num2) {

			for (int i = 0; i < row.length; i++) {
				System.out.println(row[i] + " ");
			}
			System.out.println();
		}

	}

}
