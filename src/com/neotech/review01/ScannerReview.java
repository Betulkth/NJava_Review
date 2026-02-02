package com.neotech.review01;

import java.util.Scanner;

public class ScannerReview {
	public static void main(String[] args) {
		
		// -> .next() read one word until space/enter
		// -> .next() .nextInt() .nextDouble() .nextBoolean()
		// ->  They all read until space or enter
		
		
		
		/* Scanner input = new Scanner(System.in);
		
		   System.out.println("Please enter your first name:");
	       String firstName = input.next();
		
		   System.out.println("Please enter your last name:");
  	       String lastName = input.next();
		
		   System.out.println("Your full name is:" + firstName + "-" + lastName);
		 */
			
		
		System.out.println("--------------------------------------------------------------------");
		
		
		/* -> 2 veya daha fazla sozcugu yazdiriyoruz.  ' input.nextLine(); '
		 *  
		 * Scanner input = new Scanner(System.in);
		
	        System.out.println("Please enter your first name:");
	        String firstName = input.nextLine();
	
	        System.out.println("Please enter your last name:");
	        String lastName = input.nextLine();
	
	        System.out.println("Your full name is:" + firstName + "-" + lastName); 
		 */
	
		
		
		System.out.println("--------------------------------------------------------------------");
		
		
		/*  System.out.println("Please enter an int, boolean, and double ");
		 * 
	        Scanner input = new Scanner(System.in);		
		    int num = input.nextInt();
		    boolean b = input.nextBoolean();
		    double d = input.nextDouble();
		
		    System.out.println("You entered " + num + ", " + b + " and " + d ); 
		 */
		
		
		
		System.out.println("--------------------------------------------------------------------");
		
		System.out.println("Please write a long sentence");
		
		Scanner input = new Scanner(System.in);
		String Sentence1 = input.next(); //Bugun
		String Sentence2 = input.next(); //esimle
		String Sentence3 = input.nextLine(); // birlikte tenis oynadim
		
		// cumle: Bugun esimle birlikte tenis oynadim
		
		System.out.println(Sentence1);
		System.out.println(Sentence2);
		System.out.println(Sentence3);
		
		input.close();
		
		
		
		
	}

}
