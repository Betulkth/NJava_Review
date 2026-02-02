package com.neotech.review01;

import java.util.Scanner;

public class LogicalOperator3 {

	public static void main(String[] args) {
		
		// Ask the user to enter the age
		// If age is 0 --> You are a newborn
		// If age is from 1 to 3 --> You are a baby
		// If age is from 4 to 5 --> You are a toddler
		// If age is from 6 to 12 --> You are a kid
		// If age is from 13 to 19 --> You are a teenager
		// If age >= 20 --> You are an adult
		
		
		Scanner input = new Scanner(System.in);
		System.out.println("Please enter your age:");
		int age = input.nextInt();
		
		if(age <1) {
			System.out.println("You are newborn");
		} else if (age < 4) {
			System.out.println("You are a baby");
		} else if(age < 6) {
			System.out.println("You are toddler");
		} else if(age < 12) {
			System.out.println("You are a kid");
		} else if(age < 19) {
			System.out.println("You are teenager");
		} else if (age >= 20) {
			System.out.println("You are an adult");
		} else {
			System.out.println("Invalid number, please try again");
		}

		
		
//		2nd way - 
//		String result;

//		if (age == 0) {
//			result = "newborn";
//		} else if (age >= 1 && age <= 3) { // using AND is better for range
//			result = "baby";
//		} else if (age == 4 || age == 5) { // using OR is better for individual values
//			result = "toddler";
//		} else if (age >= 6 && age <= 12) {
//			result = "kid";
//		} else if (age >= 13 && age < 20) {
//			result = "teenager";
//		} else if (age >= 20) {
//			result = "adult";
//		} else {
//			result = "alien";
//		}
//
//		System.out.println("You are a/an " + result);

		input.close();
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
