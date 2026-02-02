package com.neotech.review09;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {

	public static void main(String[] args) {
		
		List<String> asia = new LinkedList<>();  // upcasting
		
		asia.add("Japan");
		asia.add("Philippines");
		asia.add("India");
		asia.add("Philippines");
		asia.add("Turkey");
		asia.add(0, "India");
		
		
		System.out.println("asia -> " + asia);
		
		// Task
				// Iterate the Asia list and remove duplicates
				// hint: you can create a new List, add the elements one by one
				// but first check if the new list CONTAINS the country
		
		System.out.println("----Doing the same with for loop----");
		
		List<String> newList = new LinkedList<>();
		
		for(String el : asia) {
			
			if(newList.contains(el)) {
				System.out.println("The country " + el + " exist in the list");
			} else {
				newList.add(el);
			}
		}
		
		System.out.println("NewList -> " + newList);
		
		
		System.out.println("----Doing the same with iterator----");
		
		List<String> list3 = new LinkedList<>();
		
		Iterator<String> it = asia.iterator();
		
		while(it.hasNext()) {
			
			String str = it.next();
			
			// Add the country into the new list ONLY if it is not there yet
			
			if(!list3.contains(str)) {
				list3.add(str);
			}
			
			
		}
		System.out.println("List3 -> " + list3);
		
		
		
		
		

	}

}
