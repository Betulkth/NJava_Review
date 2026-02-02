package com.neotech.review10;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class WorldMap {

	public static void main(String[] args) {
		
		Map<String, String> europe = new TreeMap<>(); // ordered by the key
		europe.put("Italy", "Rome");
		europe.put("Spain", "Madrid");
		europe.put("Greece", "Athens");
		System.out.println(europe);

		Map<String, String> africa = new LinkedHashMap<>(); // order is preserved
		africa.put("Kenya", "Nairobi");
		africa.put("Gambia", "Banjul");
		africa.put("Senegal", "Dakar");
		System.out.println(africa);

		Map<String, String> asia = new HashMap<>(); // random order
		asia.put("Philippines", "Manila");
		asia.put("Bhutan", "Thimpu");
		asia.put("Turkiye", "Ankara");
		System.out.println(asia);

		// HW1 iterate europe by getting the keys
		// HW2 iterate africa by getting the values	
		
		System.out.println(africa.size());
		
		Set <String> keyEurope = europe.keySet();
		
		System.out.println(keyEurope);
		
		Collection<String> valueAfrica = africa.values();
		
		System.out.println(valueAfrica);
		
		List<Map<String, String>> world = new ArrayList<>();
		
		world.add(europe);
		world.add(asia);
		world.add(africa);
		
		System.out.println(world);
		
		System.out.println(world.size());
		
		Map<String, String> map2 = world.get(2);
		// get the element with index 2
		
		System.out.println("The element index 2 is -> " 
		+ map2);
		
		// lets iterate the world
		
		// using with enhanced loop
		
		for (Map<String, String> continent : world) {
			// System.out.println(continent);

			Set<String> countryNames = continent.keySet();

			for (String country : countryNames) {
				System.out.println(country + " -> " + continent.get(country));
			}

			
		}
		System.out.println("--------");
		// HW only for whoever is curious
		// Do it with a nested while loop
			
		
		
		
		
		
		
		
		
		
		

	}

}
