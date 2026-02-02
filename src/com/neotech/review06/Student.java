package com.neotech.review06;

public class Student {

	// instance/ object variables
	String name;
	int age;
	
	// static/class variable
	static String school;
	
	// default constructor
//	public Student() {}
		
	
	//constructor
	public Student(String name, int age){  //public ile tum projede kullanima aciyoruz
		this.name = name; // to distinguish between the paramater and instance variable
		this.age = age; // to distinguish between the local and instance variable
	}
	
	//instance/object method
	public void displayStudentInfo() {
		System.out.println("My name is: " + this.name + 
				" and my age is: " + this.age +
				" and my school is: " + Student.school);
	}
	
	
	// static/class method
	public static void main(String[] args) {
		
		// ayni sinifta oldugu icin student demeden de cagirabiliriz
		Student.school = "Neotech";
		
		// cannot be used withoud an object
		// Student.name = "Paul";		
		
	//	Student s1 = new Student(); -> hata vericek
		// we dont have a default constructor
		
		Student s2 = new Student("Risha", 28);
		s2.displayStudentInfo();  // -> instance method old icin yalnizca nesne olusturup cagirilir
	
	Student s3 = new Student("Sinem", 25);
	s3.displayStudentInfo();
	s3.name = "Max";
	s3.displayStudentInfo();
	
	}
	
	
	
}
