package com.neotech.review02;

import java.util.Scanner;

public class CalculaterSwitch {

	public static void main(String[] args) {
		/*
		 * // Ask the user to enter 2 numbers
		// Ask the user for the operator (+,-,*,/)
		// Solve it using switch
		 */

        Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter the first number:");
		double d1 = input.nextDouble();
		
		System.out.println("Please enter the second number:");
		double d2 = input.nextDouble();
		
		System.out.println("Please enter the operator(+,-,*,/)");
		String operator = input.next();
		
		
		double result = 0; // default kisminin dogru calismasi icin "0" a esitleyip birakiyoruz.
		                   // ayrica her islemin yapilmasindan sonra yeni deger aliyor
		switch(operator) {
		case "+":  // "" -> string
			result = d1 + d2;
			break;
		case "-":
			result = d1 - d2;
			break;
		case "*":
			result = d1 * d2;
			break;
		case "/":
			result = d1 / d2;
			default:
				System.out.println("Invalid operator");
		}
		if ( operator.equals("+") || operator.equals("-") || operator.equals("*") || operator.equals("/"))
		System.out.println("The result is -> " + result);
		// operatorlerin disinda bir sey yazdirmamak icin if ile specificlestirdik.
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
