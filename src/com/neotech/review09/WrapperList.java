package com.neotech.review09;

import java.util.ArrayList;
import java.util.Iterator;

public class WrapperList {

	
	public static void main(String[] args) {
		
		
		// when we create Arraylist or Linkedlist we need to wrapper 
		
		ArrayList<Integer> numbers = new ArrayList<>(); // An ArrayList is being created
		// the size is not fixed, dynamic
		
		
		boolean isEmpty = numbers.isEmpty();
		System.out.println("Is it Empty? " + isEmpty);
		System.out.println("The size is: " + numbers.size());
		
		numbers.add(new Integer(9));  // this is the long way
		numbers.add(5);  // short way auto-boxing
		numbers.add(3);
		numbers.add(1);
		numbers.add(6);
		numbers.add(8);
	
		System.out.println("The size is: " + numbers.size());
		System.out.println(numbers);
		
		boolean contains = numbers.contains(4);
		System.out.println("Does the list contain the number 4? " + contains);
		
//		numbers.remove(1);  // remove by index
//		System.out.println(numbers);
		
//		numbers.remove(new Integer(1));  // remove by object
		System.out.println(numbers);
		
		
		System.out.println("---------------------------");
		
		System.out.println("How can we iterate the ArrayList?");
		
		
		System.out.println("1st way, using the index-normal for loop");
		
		for(int i = 0; i< numbers.size(); i++) {
		//	System.out.print(numbers.get(i));
			int element = numbers.get(i); // Auto-unboxing
			System.out.print(element + " ");
		}
		System.out.println();
		
		System.out.println("2nd way, using enhanced for loop");
		
		for(int el : numbers) {
			System.out.print(el + " ");
		}
		System.out.println();
		
		System.out.println("3rd way, using the iterator?");
		
		 Iterator<Integer> it = numbers.iterator();
		
		// There are 3 methods in the iterator class
		 
		 it.hasNext(); // this method checks if there is a next element
		               // will return true/false
		 
		 it.next(); // this method will go the next element(getter)
		           // and return the next element
		
		
		it.remove(); // this method will remove the current element 
		            // from the list
		
		System.out.println(it.hasNext());
//		System.out.println(it.next());
		
		//System.out.println(it.remove());
		
		while(it.hasNext()) {
//			int element = it.next();
//			System.out.println(element);
			System.out.print(it.next() + " ");
		}
		
		System.out.println();
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
