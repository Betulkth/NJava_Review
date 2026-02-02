package com.neotech.review05;

import java.util.Arrays;

public class ArrayParameter {

	public static void main(String[] args) {

		int[] array = {8, 6, 4, 2, 0};
		
		String arr = Arrays.toString(array);
		System.out.println(arr);
		
		System.out.println(Arrays.toString(array));
		
		ArrayParameter ap = new ArrayParameter();
		int result = ap.largestNumber(array);
		
		System.out.println(result);
	}	
	
	
	
		// input -> int[] (an array of integers)
		// logic -> given an array, find the largest number
		// output -> int (the largest number)
		// visibility -> public
	    // usage  -> non-static (you need an object to execute the method)
	
		public int largestNumber(int[] arry) {
			
			int largest = arry[0];
			
			for(int el : arry) {
				
				if(el > largest) {
					
					largest = el;
				}
			} return largest;
			
		} 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	

}
