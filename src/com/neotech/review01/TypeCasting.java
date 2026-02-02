package com.neotech.review01;

public class TypeCasting {

	public static void main(String[] args) {
		
		// byte < short < int < long < float < double 
		
		
		int num1 = 81;          //widening
		double d1 = num1;
		
		System.out.println(d1);
		
		byte num2 = (byte) num1;           //widening
		System.out.println(num2);
		
		num1 = 450;        //re-assigning
		
		byte num3 = (byte) num1;        //narrowing
		System.out.println(num3);
		
		byte num4 = 50;
		int num5 = num4;
		System.out.println(num2);
		
		double d2 = 7.999;
		int num6 = (int) d2;
		
		
		
		
		
		
		
		
		
		

	}

}
