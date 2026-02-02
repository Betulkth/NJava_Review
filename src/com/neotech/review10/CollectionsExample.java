package com.neotech.review10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class CollectionsExample {

	public static void main(String[] args) {
		
		// Collections Framework -- All interface and implementations
		// Collection Interface --- Only one interface
		// Collection class -- It is a helper/utility(fayda) class
		
		Set <Integer> numbers = new HashSet<>(); // upcasting
		
		numbers.add(92);
		numbers.add(36);
		numbers.add(83);
		numbers.add(19);
		numbers.add(47);
		numbers.add(51);
		
		System.out.println(numbers);
		// random order
		
		Integer min = Collections.min(numbers);
		System.out.println("min -> " + min);
		
		System.out.println("max -> " + Collections.max(numbers));
		
		// SET can not be SORTED/ORDERED
		// Collections.sort(numbers);
		
		// LIST can be sorted/ordered
		List<Integer> numberList = new ArrayList<>(numbers);
		System.out.println("List before sorting -> " + numberList);
		// random order
		// we converted the list to arraylist
		
		Collections.sort(numberList);
		System.out.println("List after sorting -> " + numberList);
		// HW for Elma. Check if you can remove duplicates using the Collections class
		
		
		
		//System.out.println(numberList);
		System.out.println("-------------------");
		
		List <String> students = new LinkedList<>();
		
		students.add("betul");
		students.add("sinem");
		students.add("madi");
		students.add("umut");
		students.add("max");
		students.add("zoe");
		
		System.out.println(Collections.min(students));
		System.out.println(Collections.max(students));
		// alfabetik siraya gore degenlendirdi
		
		Collections.sort(students);
		System.out.println(students);
		// sort -> alfabetik
		
	
		int [] arr = {9, 2, 5, 6, 4};
		Arrays.sort(arr);
		
		System.out.println(Arrays.toString(arr));
		
		
		
		
		
		
		
	}

}
