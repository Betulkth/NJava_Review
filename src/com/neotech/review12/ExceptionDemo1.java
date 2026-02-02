package com.neotech.review12;

public class ExceptionDemo1 {

	public static void main(String[] args) {
		
		division(12,6);
		division(7,0);
		division(20,5);
		
		
		
	}

	
	
	
	
	
	public static void division(int num1, int num2) {
		
		// we do not have finally block in Try-Catch
		// it is only will execute when something wrong
		// finally block will always be executed
		try {
			
		int result = num1/num2;
		System.out.println("result -> " + result);
		
		} catch (ArithmeticException ex) {
			
			//Write the problem/exception into a file
			System.out.println("Problem when dividing " + num1 + " by " + num2);
			
			
//			System.out.println("Exception -> " + ex);   --> exception ismi
//			System.out.println("Exeption message -> " + ex.getMessage());    --> errorun specific ne oldugu
//			ex.printStackTrace();     --> konsoldaki butun error mesaji
		} finally {
			System.out.println("This finall block will be execute after every division");
		}
		
		
	}
	
	
	
	
	
	
	
	
	
}
