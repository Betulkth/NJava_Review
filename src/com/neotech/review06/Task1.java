package com.neotech.review06;

public class Task1 {

	/*
	 * Create a method what will get an array of integers
	 * and return the sum
	 * Make the method protected
	 * 
	 */
	
	/*
	 * Task2
	 * Create method that will get an array of integers
	 * and return the average as a double
	 * make the method private
	 */
	
	
	private double averageOfArray(int[] arr) {
		
		// Can I use method() inside of the method? YES
		
		double sum = sumOfArray(arr);
		
		double avg = sum/arr.length;
		return avg;
		
		
		
	}
// private double averageOfArray(int[] arr) {		
//		int sum=0;
//		double ave = 0;
//		for(int i =0; i<= arr.length-1; i++) {
//			sum += arr[i];
//			ave = sum/arr.length;
//			System.out.println(arr[i]);
//		}
//		
//		return ave;
//	}
	
	
	
	protected int sumOfArray(int[]arr) { // static -> nesne olusturmadan cagirabilirim
		
		int sum = 0;
		for(int el : arr) {
			sum+=el;
			
		}
		
		return sum;
	}
	
	
	
	
	
	public static void main(String[] args) {
		int[] array = {1, 5, 9, 6, 26, 24};
		Task1 obj1 = new Task1();
		
		obj1.sumOfArray(array);
		obj1.averageOfArray(array);
		
		System.out.println("Sum is: " + obj1.sumOfArray(array));
		System.out.println("Average is: " + obj1.averageOfArray(array));

		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
