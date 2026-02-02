package com.neotech.review04;

public class MaxNumIn2Darray {

	public static void main(String[] args) {

		// Find the biggest number in 2D array

		int[][] b = {

				{ -2, 3, 5 }, { 2, 4, 7 }, { 8, 1, -9 }, { 3, 5, 1 }

		};

		int biggest = b[0][0];

		for (int row = 0; row < b.length; row++) {

			for (int col = 0; col < b[row].length; col++) {
				int element = b[row][col];

				if (element > biggest) {
					// I found a bigger element
					// i have to update the biggest
					biggest = element;

				}

			}

		}
		System.out.println("The biggest number is: " + biggest);

		int max = b[0][0];

		for (int[] row : b) {

			for (int element : row) {

				if (element > max) {
					max = element ;
				}

			}

		}
		System.out.println("The biggest number is: " + max);

	}

}
