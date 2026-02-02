package com.neotech.review04;

public class School {
	public static void main(String[] args) {
		// Create a class of Student
		// int studentNr, String name, int gradeLevel
		// study(), sleep()

		// Create a class of Teacher
		// String name, double salary, String subject
		// teach(), yellAtStudent()

		// Create a class School with a main method
		// Create 2 objects/instances of Student class
		// Create 1 object of Teacher class
		
		Student s1 = new Student();
		
		s1.studentNr = 46521;
		s1.name = "Betul";
		s1.gradeLevel = 5;
		
		String stu = s1.study("mese");
		System.out.println(stu);
		
		String sle = s1.sleep();
		System.out.println(sle);
		
		Teacher t1 = new Teacher();
		
		t1.name = "Ayca";
		t1.salary = 200000;
		t1.subject = "Java";
		
		String badbehavor = t1.yellAtStudent();
		System.out.println(badbehavor);
		
		String goodThing = t1.teach();
		System.out.println(goodThing);
		
		
		
	}

}
