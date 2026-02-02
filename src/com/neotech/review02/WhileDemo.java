package com.neotech.review02;

public class WhileDemo {

	public static void main(String[] args) {
		
		String greeting = "Miremengjes";
//		System.out.println(greeting);
//		System.out.println(greeting);
//		System.out.println(greeting);
//		System.out.println(greeting);
//		System.out.println(greeting);
		
		int number = 0;
		
		while(number <= 5) {
			
			System.out.println(number + " - " + greeting );
			number++; // bunun nereye yazildigi cok onemli.
			
		}
		
		System.out.println("------------------------------------------");
		
		int count = 5;
		while(count > 0) {
			System.out.println("Happy mother's day!");
			count--;
		}
		
		System.out.println("------------------------------------------");
		
		int i = 0;
		while(true) {
			if(i == 2) {
			//break;
				continue;
		}
			System.out.println(greeting);
			i++;
	  }
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
