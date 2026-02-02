package com.neotech.review02;

public class SwitchWithMissingBreaks {

	public static void main(String[] args) {
		
		int number = 7;
		switch(number) {
		case 3:
			System.out.println("3");
		case 4:
			System.out.println("4");
		case 5:
			System.out.println("5");
		case 6:
			System.out.println("6");
		break;
		case 7:
			System.out.println("7");
			default:
				System.out.println("The number was not 3,4,5,6 or 7");
		}

		/* Limitation of Switch
		 * 1. You cannot have duplicate(tekrarlayan) cases
		 * 2. You should be careful with breaks
		 * 3. You cannot have logical operators like if else 
		 * if (number == 5 || number == 6) {
		 * }
		 * if (number > 10)
		 * 4. You cannot use double
	 */
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
