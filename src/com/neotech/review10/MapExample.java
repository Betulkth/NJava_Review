package com.neotech.review10;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapExample {

	public static void main(String[] args) {
		
		
	Map<Integer, String> phones = new HashMap<>();
	
	phones.put(505975, "Brad Pitt");
	phones.put(745505, "Taylor Swift");
	phones.put(505875, "Beyonce");	
	phones.put(654975, "Max");	
	phones.put(365975, "Zoe");
	
	phones.replace(365975, "Madi");
	phones.put(365975, "Madi");
	
	System.out.println(phones);
	
	String name = phones.get(505875);
	System.out.println(name + " is calling...");

	name = phones.get(365);
	System.out.println(name + " is calling...");
		
		System.out.println(phones.containsKey(365975));
		
		phones.remove(123456789); // Will remove the pair/entry from the map

		System.out.println("The size of my phonebook is -> " + phones.size());

		// You CANNOT iterate the MAP
		
		// Let's get all the KEYS and store them into SET
		
		Set<Integer> keys = phones.keySet();
		
		for(Integer el : keys) {
			System.out.print(el + " ");
		}
		System.out.println();
		System.out.println();
		
		
		// Let's get all the VALUES and store them into COLLECTION
		Collection<String> values = phones.values();
		
		Iterator<String> it = values.iterator();
		
		while(it.hasNext()) {
			
			String str = it.next();
			System.out.println(str + " ");
		}
		System.out.println();
		
//		Integer number = itNums.next();
//
//		// Find the name/value by using the number/key
//		String personName = phonebook.get(number);
//		System.out.println(number + " -> " + personName);
		
		
		
		// Map is one-directional, from the KEY to the VALUE
					// From the value we CANNOT find the key
					// phonebook.get(personName);
		
		
		
		
		
		
		
		
		
		
	}

}
