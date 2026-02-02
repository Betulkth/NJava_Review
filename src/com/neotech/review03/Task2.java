package com.neotech.review03;

import java.util.Scanner;

public class Task2 {

	public static void main(String[] args) {
		
		
		// Ask the user: How many numbers do you want to store in the array?
		// Ask him to enter the numbers: Read numbers and enter them into the array
		// Print the numbers from the array
		
		
		Scanner input = new Scanner(System.in); 
		
		System.out.println("How many numbers do you want to store in the array?: ");
		int size = input.nextInt();
		
		// declaring the array
		int [] array = new int [size];
		
		// read the numbers and enter them into the array
		
		for (int i = 0; i < size; i++) {
		System.out.print("Please enter the numbers: ");
		array[i] = input.nextInt();
		}
		
		// print the numbers from the array
		System.out.println("Let's print the numbers from the array");
		
		for(int i = 0; i < array.length; i++) {
			System.out.println(array[i] + ","); 
		}
		
		System.out.println();
		
		// 2nd way:
		
		System.out.println("Let's print the numbers using enhanced for loop");
		
		for(int num : array) {
			System.out.println(num + " ");
		}
		
		
		
		
		
		
		
		
		
		
		

	}

}
