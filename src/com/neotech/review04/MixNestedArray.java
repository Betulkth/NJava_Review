package com.neotech.review04;

public class MixNestedArray {

	public static void main(String[] args) {

		int[][] nums = {
				// i have 3 array but
				{ 7, 2 }, // 2 element
				{ 9, 3, 8, 1 }, // 4 element
				{ 6 } // 1 element

		};

		System.out.println(nums[1][2]);

		System.out.println("the number of rows is -> " + nums.length);

		System.out.println("the length of the row with index 1 -> " + nums[1].length);

		System.out.println("the length of the row with index 2 -> " + nums[2].length);

		System.out.println("-------------------------------");

		for (int row = 0; row < nums.length; row++) {
			// the length of the specific row

			for (int col = 0; col < nums[row].length; col++) {
				// different row different length
				System.out.print(nums[row][col] + " ");
			}
			System.out.println();
		}

		// nested loop

		for (int[] row : nums) {

			for (int element : row) {
				System.out.print(element + " ");
			}
			System.out.println();
		}

	}

}
