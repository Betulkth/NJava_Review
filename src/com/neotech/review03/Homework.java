package com.neotech.review03;

import java.util.Scanner;

public class Homework {

	public static void main(String[] args) {

		// Homework-Practice
		// Print the sum of the numbers in the array
		// 1. Using Normal for loop
		// 2. Using Enhanced/advanced or loop

		Scanner input = new Scanner(System.in);
		int sum = 0;
		int sum2 = 0;

		System.out.println("Please enter how many numbers do you want to store in the array:  ");
		int size = input.nextInt();

		int[] array = new int[size];

		for (int i = 0; i < size; i++) {
			System.out.println("Please enter the numbers: ");
			array[i] = input.nextInt();
		}
		
		
		for(int i = 0; i < array.length; i++) {
			sum += array[i];
		}
		System.out.println("The sum of the array: " + sum);
		
		System.out.println("---------------------------------------------------------------");
		
		// with enhanced for loop
		
		for(int num : array) {
			sum2 += num;
		}
		System.out.println("The sum of the array: " + sum2);

	}

}
