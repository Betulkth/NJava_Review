package com.neotech.review11;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class EnglishSpanishDictionary {

	public static void main(String[] args) {
	
		
		Map<String, String> dictionary = new TreeMap<>();
		
		dictionary.put("house", "casa");
		dictionary.put("cat", "gato");
		dictionary.put("donkey", "burro");
		dictionary.put("flag", "bandera");
		dictionary.put("banner", "bandera");
		
		System.out.println("Map -> " + dictionary);
		
		System.out.println("---------------------");
		// in Map the Keys are -> unique
		
		// Set -> No duplicates
		// List -> Insertion order is preserved(korunur)
		
		
		Set<String> keys = dictionary.keySet();
		System.out.println("Keys -> " + keys);
		
		// values can be duplicates -> collections
		Collection<String> values = dictionary.values();
		System.out.println("Values -> " + values);
		
		System.out.println("---------------------");
		
		Set<Entry<String, String>> entries = dictionary.entrySet();
		System.out.println("entries -> " + entries);
		
		for(Entry<String,String>pair : entries) {
			//System.out.print(pair + " ");
			
			String k = pair.getKey();
			String v = pair.getValue();
			
			System.out.print(k + " -> " + v);
		System.out.println();
			
		}System.out.println();
		
		Iterator<Entry<String,String>> it = entries.iterator();
		
		while(it.hasNext()) {
			
			Entry<String,String> el = it.next();
			
			System.out.println(el.getKey() + " : " + el.getValue());
		}
		
		
		
		
		
		
		

	}

}
