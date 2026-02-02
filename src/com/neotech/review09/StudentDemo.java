package com.neotech.review09;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentDemo {

	public static void main(String[] args) {
ArrayList <Student> studentList = new ArrayList<>();
		
		// studentList.add("Betul"); // Not possible to store String
		// it is a name of object from the Student class
		
		Student s1 = new Student("Waridi"); // Creating an object of Student
		
		studentList.add(s1);  // Adding the student object into the ArrayList
		studentList.add(new Student("Umut")); // Adding the new student object directly
		
		studentList.add(new Student("Elma"));

		System.out.println("Size -> " + studentList.size());
		
		System.out.println("----Enhanced for loop----");
		
		for(Student el : studentList) {
			el.studentInfo();
			
		}
		
		System.out.println("----Iterator----");
		
		Iterator<Student> it = studentList.iterator();
		
		while(it.hasNext()) {
			
			// 1st way
						// Student s = it.next();
						// s.studentInfo();
			it.next().studentInfo(); // method chaining
			
		}

	}

}
