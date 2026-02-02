package com.neotech.review09;

import java.util.ArrayList;

public class NonGeneric {

	public static void main(String[] args) {
		
		
		// This is same as Non-Generic
		// ArrayList<Object> arrList = new ArrayList<>();
		
		
		ArrayList europe = new ArrayList<>();  // non-generic
		
		// arrayListin icinde specific bir type koymadik
		europe.add("England");
		europe.add(55);
		europe.add('$');
		europe.add(true);
		
		
		for(Object el : europe) {
			System.out.print(el +" ");
		}
		
		
		
		
		
		
		
		
		

	}

}
