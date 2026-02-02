package com.neotech.review05;

import java.util.Arrays;

public class SplitDemo {

	public static void main(String[] args) {
		
		
		String longStr = "I am very happy today because today is not Monday";

		String [] split1 = longStr.split("today");
		
		System.out.println(split1.length);
		
		System.out.println(Arrays.toString(split1));  //1
		
		for (String element: split1) {
			System.out.print(element);   //2
		}
		
		System.out.println();
		
		for (int i = 0; i < split1.length; i++) {
			System.out.print(split1[i]);  //3
		}
		
		System.out.println();
		
		System.out.println("------------------------------");
		
		longStr = "I like number 5 and 6 because 7 ate 9.";
		
		String [] stringArray = longStr.split("[0-9]");
		
		for(String element : stringArray ) {
			System.out.print(element);
		}
		System.out.println();

		System.out.print(Arrays.toString(stringArray));
		
		
		
		
	}

}
