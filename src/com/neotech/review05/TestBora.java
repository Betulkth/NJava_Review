package com.neotech.review05;

public class TestBora {

	public static void main(String[] args) {

		Bora b = new Bora();

		b.addTwoNumbers();  // no return konsol yazmiyor

		b.addTwoNumbersThatIgive(5, 7);  // ->12  no return konsol yazmiyor

		int result1 = b.addTwoNumbersAndGiveMeTheResult();  // ->5

		int result2 = b.addTwoNumbersThatIgiveAndGiveMeTheResult(8, 5);  // ->13

		if (result2 == 13) {
			System.out.println("Good job Bora!");
		} else {
			System.out.println("I still love you, try again");
		}



		System.out.println(result1); //5

		System.out.println(result2);  //13

		System.out.println(b.addTwoNumbersAndGiveMeTheResult());  //5

		// I can directly print the result/ return of the method
		System.out.println(b.addTwoNumbersThatIgiveAndGiveMeTheResult(8, 5)); //13
		
		

	}
}
