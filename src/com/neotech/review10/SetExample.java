package com.neotech.review10;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetExample {

	// What is different between LIST and SET
	// LIST PRESERVES THE INSERTION ORDER BUT SET DOES NOT
	// LIST CONTAINS DUPLICATES, BUT SET CONTAINS UNIQUE OBJECTS
	
	// get/add/remove by index is not allowed by Set
	// so we also can not use Index for loop with Set
	// SET can not be sorted
	
	
	public static void main(String[] args) {
		
// sira korunur, duplicate olamaz
       Set<String> africaLinked = new LinkedHashSet<>();

    // add method -> collectiondan geliyor
       africaLinked.add("Nigeria");
       africaLinked.add("Morocco");
       africaLinked.add("Algeria");
       africaLinked.add("Gana");
       
       System.out.println("LinkedSet -> " + africaLinked);
       // same order, no duplicates
       
       
       System.out.println(africaLinked.size()); // size method -> collectiondan geliyor
       
       africaLinked.add("Morocco"); 
       // size did not change bc set does not allow DUPLICATE
       
       // add with index(2, "Morocco) bu method listte mevcut, sette degil
       // compile time error
    
       // random sirlama, duplicate olamaz
       Set <String> africaHash = new HashSet<>(africaLinked);
       System.out.println("HashSet -> " + africaHash);
       // no duplicates, random order
       
       
       Set<String> africaTree = new TreeSet<>(africaHash);
       System.out.println("TreeSet -> " + africaTree);
       // no duplicates, alfabetik order
       
       
       int size = africaTree.size();
       boolean contains = africaTree.contains("Betul");
       boolean empty = africaTree.isEmpty();
       
       boolean ableToRemove = africaTree.remove("Morocco");
       System.out.println("TreeSet -> " + africaTree);
       System.out.println(ableToRemove);
       System.out.println("-----------");
       
    // Note: We are NOT able to get/add/remove by index in a SET
    		// africaTree.get(2);
       // index for loop will not work with set
       
       System.out.println("Using with enhanced for Loop");
        for(String el : africaTree) {
    	   
    	   System.out.print(el + " ");
       }System.out.println();
       
       
       
       System.out.println();
       System.out.println("Using with Iterator");
       Iterator<String> it = africaTree.iterator();
       
       while(it.hasNext()) {
    	   
    	   System.out.print(it.next() + " ");
       }System.out.println();
       
       
       
       
       
       
       
	}

}
