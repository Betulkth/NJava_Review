package com.neotech.review11;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class StudentPassFail {

	public static void main(String[] args) {
		
		Map<String, Integer> studentGradeMap = new TreeMap<>();
		
		studentGradeMap.put("Betul", 100);
		studentGradeMap.put("Max", 65);
		studentGradeMap.put("Zoe", 95);
		studentGradeMap.put("Madi", 60);
		studentGradeMap.put("Sinem", 85);
		
		System.out.println("Student Grade Map -> " + studentGradeMap );
		
		// passing grade is 70
		
		Map<String, Integer> passingStudents = new TreeMap<>();
		Map<String, Integer> failingStudents = new TreeMap<>();
		
		
		for(String studentName : studentGradeMap.keySet()) {
			
			// get the scroe by using the student name
			Integer score = studentGradeMap.get(studentName);
			
			if(score >= 70) {
				// passing
				passingStudents.put(studentName, score);
				
			} else {
				
				failingStudents.put(studentName, score);
			}
			
		}
		System.out.println("Passing Students -> " + passingStudents);
		System.out.println("Failing Students -> " + failingStudents);

		System.out.println("--------------------------------");
		
		// do the same task using Entry Set
		
		Set<Entry<String, Integer>> entries = studentGradeMap.entrySet();
		
		// re-initialize the maps
				passingStudents = new TreeMap<>();
				failingStudents = new TreeMap<>();
		
	for(Entry<String,Integer> el : entries) {
			
			
			
			if (el.getValue() >= 70) {
				passingStudents.put(el.getKey(), el.getValue());
			} else {
				failingStudents.put(el.getKey(), el.getValue());
			}
			
		}
	System.out.println("Passing Students -> " + passingStudents);
	System.out.println("Failing Students -> " + failingStudents);
	
		System.out.println();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
