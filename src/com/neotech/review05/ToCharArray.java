package com.neotech.review05;

import java.util.Arrays;

public class ToCharArray {

	public static void main(String[] args) {

		String longStr = "I am very happy today because today is not Monday";

		System.out.println(longStr.length());
		
		System.out.println("--------------------");
		
		char [] ToCharArray =longStr.toCharArray();
		
		System.out.println(ToCharArray.length);
		
		System.out.println("--------------------");
		
		for(char element : ToCharArray) {
			System.out.print(element + ",");
		}
		System.out.println();
		
		System.out.println("--------------------");
		
		System.out.println(Arrays.toString(ToCharArray));
		
		System.out.println("--------------------");
		
		for(int i =0; i< ToCharArray.length; i++) {
			System.out.print(ToCharArray[i]);
		}
		System.out.println();
		
		
		System.out.println("--------------------");
		// Task: print the whole array but replace 'a' with 'e'
		// do not use the replace/replaceall method
		
		for(char el : ToCharArray) {
		//	System.out.print(el);
			
			if(el == 'a') 
				System.out.print('e');
			 else 
				System.out.print(el);
			// tek bir if staement kurdugunda {} bunlari silebilirsin
			
	}
		System.out.println();
		
		
		
		
		
		
		
		
	}

}
